package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class m2d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final j2d[] y = new j2d[3];
    public final j2d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public l2d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public m2d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        j2d[] j2dVarArr = y;
        if (j2dVarArr[i] == null) {
            j2dVarArr[i] = new j2d(context.getApplicationContext(), i);
        }
        j2d j2dVar = j2dVarArr[i];
        this.a = j2dVar;
        j2dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        k2d k2dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                l2d l2dVar = this.e;
                if (z) {
                    k2dVar = new k2d(this.r, this.s, this.w, this.x);
                } else {
                    k2dVar = null;
                }
                l2dVar.e = k2dVar;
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
        l2d l2dVar = new l2d(this, new Surface(surfaceTexture), this.d);
        this.e = l2dVar;
        j2d j2dVar = this.a;
        j2dVar.e.add(l2dVar);
        j2dVar.f = (l2d[]) j2dVar.e.toArray(new l2d[0]);
        j2dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        l2d l2dVar = this.e;
        this.e = null;
        if (l2dVar != null) {
            j2d j2dVar = this.a;
            j2dVar.getClass();
            l2dVar.c = false;
            j2dVar.e.remove(l2dVar);
            j2dVar.f = (l2d[]) j2dVar.e.toArray(new l2d[0]);
            j2dVar.b.post(new kwc(j2dVar, l2dVar, (byte) 16));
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
        l2d l2dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (l2dVar = this.e) != null && l2dVar.d) {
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
        l2d l2dVar = this.e;
        if (l2dVar != null) {
            l2dVar.e = null;
            this.a.c();
        }
    }
}
