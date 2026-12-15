package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class h2d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final e2d[] y = new e2d[3];
    public final e2d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public g2d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public h2d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        e2d[] e2dVarArr = y;
        if (e2dVarArr[i] == null) {
            e2dVarArr[i] = new e2d(context.getApplicationContext(), i);
        }
        e2d e2dVar = e2dVarArr[i];
        this.a = e2dVar;
        e2dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        f2d f2dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                g2d g2dVar = this.e;
                if (z) {
                    f2dVar = new f2d(this.r, this.s, this.w, this.x);
                } else {
                    f2dVar = null;
                }
                g2dVar.e = f2dVar;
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
        g2d g2dVar = new g2d(this, new Surface(surfaceTexture), this.d);
        this.e = g2dVar;
        e2d e2dVar = this.a;
        e2dVar.e.add(g2dVar);
        e2dVar.f = (g2d[]) e2dVar.e.toArray(new g2d[0]);
        e2dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        g2d g2dVar = this.e;
        this.e = null;
        if (g2dVar != null) {
            e2d e2dVar = this.a;
            e2dVar.getClass();
            g2dVar.c = false;
            e2dVar.e.remove(g2dVar);
            e2dVar.f = (g2d[]) e2dVar.e.toArray(new g2d[0]);
            e2dVar.b.post(new xxc(e2dVar, g2dVar, (byte) 15));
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
        g2d g2dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (g2dVar = this.e) != null && g2dVar.d) {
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
        g2d g2dVar = this.e;
        if (g2dVar != null) {
            g2dVar.e = null;
            this.a.c();
        }
    }
}
