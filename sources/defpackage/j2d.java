package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class j2d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final g2d[] y = new g2d[3];
    public final g2d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public i2d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public j2d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        g2d[] g2dVarArr = y;
        if (g2dVarArr[i] == null) {
            g2dVarArr[i] = new g2d(context.getApplicationContext(), i);
        }
        g2d g2dVar = g2dVarArr[i];
        this.a = g2dVar;
        g2dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        h2d h2dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                i2d i2dVar = this.e;
                if (z) {
                    h2dVar = new h2d(this.r, this.s, this.w, this.x);
                } else {
                    h2dVar = null;
                }
                i2dVar.e = h2dVar;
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
        i2d i2dVar = new i2d(this, new Surface(surfaceTexture), this.d);
        this.e = i2dVar;
        g2d g2dVar = this.a;
        g2dVar.e.add(i2dVar);
        g2dVar.f = (i2d[]) g2dVar.e.toArray(new i2d[0]);
        g2dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        i2d i2dVar = this.e;
        this.e = null;
        if (i2dVar != null) {
            g2d g2dVar = this.a;
            g2dVar.getClass();
            i2dVar.c = false;
            g2dVar.e.remove(i2dVar);
            g2dVar.f = (i2d[]) g2dVar.e.toArray(new i2d[0]);
            g2dVar.b.post(new iwc(g2dVar, i2dVar, (byte) 16));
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
        i2d i2dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (i2dVar = this.e) != null && i2dVar.d) {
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
        i2d i2dVar = this.e;
        if (i2dVar != null) {
            i2dVar.e = null;
            this.a.c();
        }
    }
}
