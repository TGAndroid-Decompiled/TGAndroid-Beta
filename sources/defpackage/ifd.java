package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class ifd extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final ffd[] y = new ffd[3];
    public final ffd a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public hfd e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public ifd(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        ffd[] ffdVarArr = y;
        if (ffdVarArr[i] == null) {
            ffdVarArr[i] = new ffd(context.getApplicationContext(), i);
        }
        ffd ffdVar = ffdVarArr[i];
        this.a = ffdVar;
        ffdVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        gfd gfdVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                hfd hfdVar = this.e;
                if (z) {
                    gfdVar = new gfd(this.r, this.s, this.w, this.x);
                } else {
                    gfdVar = null;
                }
                hfdVar.e = gfdVar;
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
        hfd hfdVar = new hfd(this, new Surface(surfaceTexture), this.d);
        this.e = hfdVar;
        ffd ffdVar = this.a;
        ffdVar.e.add(hfdVar);
        ffdVar.f = (hfd[]) ffdVar.e.toArray(new hfd[0]);
        ffdVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        hfd hfdVar = this.e;
        this.e = null;
        if (hfdVar != null) {
            ffd ffdVar = this.a;
            ffdVar.getClass();
            hfdVar.c = false;
            ffdVar.e.remove(hfdVar);
            ffdVar.f = (hfd[]) ffdVar.e.toArray(new hfd[0]);
            ffdVar.b.post(new a9d(ffdVar, hfdVar, (byte) 18));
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
        hfd hfdVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (hfdVar = this.e) != null && hfdVar.d) {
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
        hfd hfdVar = this.e;
        if (hfdVar != null) {
            hfdVar.e = null;
            this.a.c();
        }
    }
}
