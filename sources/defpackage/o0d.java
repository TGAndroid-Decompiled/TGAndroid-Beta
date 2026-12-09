package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class o0d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final l0d[] y = new l0d[3];
    public final l0d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public n0d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public o0d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        l0d[] l0dVarArr = y;
        if (l0dVarArr[i] == null) {
            l0dVarArr[i] = new l0d(context.getApplicationContext(), i);
        }
        l0d l0dVar = l0dVarArr[i];
        this.a = l0dVar;
        l0dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        m0d m0dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                n0d n0dVar = this.e;
                if (z) {
                    m0dVar = new m0d(this.r, this.s, this.w, this.x);
                } else {
                    m0dVar = null;
                }
                n0dVar.e = m0dVar;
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
        n0d n0dVar = new n0d(this, new Surface(surfaceTexture), this.d);
        this.e = n0dVar;
        l0d l0dVar = this.a;
        l0dVar.e.add(n0dVar);
        l0dVar.f = (n0d[]) l0dVar.e.toArray(new n0d[0]);
        l0dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        n0d n0dVar = this.e;
        this.e = null;
        if (n0dVar != null) {
            l0d l0dVar = this.a;
            l0dVar.getClass();
            n0dVar.c = false;
            l0dVar.e.remove(n0dVar);
            l0dVar.f = (n0d[]) l0dVar.e.toArray(new n0d[0]);
            l0dVar.b.post(new gwc(l0dVar, n0dVar, (byte) 15));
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
        n0d n0dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (n0dVar = this.e) != null && n0dVar.d) {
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
        n0d n0dVar = this.e;
        if (n0dVar != null) {
            n0dVar.e = null;
            this.a.c();
        }
    }
}
