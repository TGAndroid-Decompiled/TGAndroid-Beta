package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class v0g extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final s0g[] y = new s0g[3];
    public final s0g a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public u0g e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public v0g(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        s0g[] s0gVarArr = y;
        if (s0gVarArr[i] == null) {
            s0gVarArr[i] = new s0g(context.getApplicationContext(), i);
        }
        s0g s0gVar = s0gVarArr[i];
        this.a = s0gVar;
        s0gVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        t0g t0gVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                u0g u0gVar = this.e;
                if (z) {
                    t0gVar = new t0g(this.r, this.s, this.w, this.x);
                } else {
                    t0gVar = null;
                }
                u0gVar.e = t0gVar;
                this.a.c();
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        setPaused(this.h);
    }

    @Override
    public final void onDetachedFromWindow() {
        this.n = false;
        this.f = false;
        Choreographer.getInstance().removeFrameCallback(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.n = false;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        u0g u0gVar = new u0g(this, new Surface(surfaceTexture), this.d);
        this.e = u0gVar;
        s0g s0gVar = this.a;
        s0gVar.e.add(u0gVar);
        s0gVar.f = (u0g[]) s0gVar.e.toArray(new u0g[0]);
        s0gVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        u0g u0gVar = this.e;
        this.e = null;
        if (u0gVar != null) {
            s0g s0gVar = this.a;
            s0gVar.getClass();
            u0gVar.c = false;
            s0gVar.e.remove(u0gVar);
            s0gVar.f = (u0g[]) s0gVar.e.toArray(new u0g[0]);
            s0gVar.b.post(new psf(s0gVar, u0gVar, (byte) 22));
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        u0g u0gVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (u0gVar = this.e) != null && u0gVar.d) {
            this.n = true;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setPaused(boolean z) {
        this.h = z;
        Choreographer.getInstance().removeFrameCallback(this);
        if (this.f && !z) {
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        u0g u0gVar = this.e;
        if (u0gVar != null) {
            u0gVar.e = null;
            this.a.c();
        }
    }
}
