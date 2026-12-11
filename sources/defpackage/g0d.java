package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class g0d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final d0d[] y = new d0d[3];
    public final d0d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public f0d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public g0d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        d0d[] d0dVarArr = y;
        if (d0dVarArr[i] == null) {
            d0dVarArr[i] = new d0d(context.getApplicationContext(), i);
        }
        d0d d0dVar = d0dVarArr[i];
        this.a = d0dVar;
        d0dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        e0d e0dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                f0d f0dVar = this.e;
                if (z) {
                    e0dVar = new e0d(this.r, this.s, this.w, this.x);
                } else {
                    e0dVar = null;
                }
                f0dVar.e = e0dVar;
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
        f0d f0dVar = new f0d(this, new Surface(surfaceTexture), this.d);
        this.e = f0dVar;
        d0d d0dVar = this.a;
        d0dVar.e.add(f0dVar);
        d0dVar.f = (f0d[]) d0dVar.e.toArray(new f0d[0]);
        d0dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        f0d f0dVar = this.e;
        this.e = null;
        if (f0dVar != null) {
            d0d d0dVar = this.a;
            d0dVar.getClass();
            f0dVar.c = false;
            d0dVar.e.remove(f0dVar);
            d0dVar.f = (f0d[]) d0dVar.e.toArray(new f0d[0]);
            d0dVar.b.post(new xvc(d0dVar, f0dVar, (byte) 15));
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
        f0d f0dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (f0dVar = this.e) != null && f0dVar.d) {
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
        f0d f0dVar = this.e;
        if (f0dVar != null) {
            f0dVar.e = null;
            this.a.c();
        }
    }
}
