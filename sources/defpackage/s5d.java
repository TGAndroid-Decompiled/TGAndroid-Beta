package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class s5d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final p5d[] y = new p5d[3];
    public final p5d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public r5d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public s5d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        p5d[] p5dVarArr = y;
        if (p5dVarArr[i] == null) {
            p5dVarArr[i] = new p5d(context.getApplicationContext(), i);
        }
        p5d p5dVar = p5dVarArr[i];
        this.a = p5dVar;
        p5dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        q5d q5dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                r5d r5dVar = this.e;
                if (z) {
                    q5dVar = new q5d(this.r, this.s, this.w, this.x);
                } else {
                    q5dVar = null;
                }
                r5dVar.e = q5dVar;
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
        r5d r5dVar = new r5d(this, new Surface(surfaceTexture), this.d);
        this.e = r5dVar;
        p5d p5dVar = this.a;
        p5dVar.e.add(r5dVar);
        p5dVar.f = (r5d[]) p5dVar.e.toArray(new r5d[0]);
        p5dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        r5d r5dVar = this.e;
        this.e = null;
        if (r5dVar != null) {
            p5d p5dVar = this.a;
            p5dVar.getClass();
            r5dVar.c = false;
            p5dVar.e.remove(r5dVar);
            p5dVar.f = (r5d[]) p5dVar.e.toArray(new r5d[0]);
            p5dVar.b.post(new c5d(p5dVar, r5dVar, (byte) 2));
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        r5d r5dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (r5dVar = this.e) != null && r5dVar.d) {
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
        r5d r5dVar = this.e;
        if (r5dVar != null) {
            r5dVar.e = null;
            this.a.c();
        }
    }
}
