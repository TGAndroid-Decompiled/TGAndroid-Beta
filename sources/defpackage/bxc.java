package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class bxc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final ywc[] y = new ywc[3];
    public final ywc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public axc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public bxc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        ywc[] ywcVarArr = y;
        if (ywcVarArr[i] == null) {
            ywcVarArr[i] = new ywc(context.getApplicationContext(), i);
        }
        ywc ywcVar = ywcVarArr[i];
        this.a = ywcVar;
        ywcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        zwc zwcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                axc axcVar = this.e;
                if (z) {
                    zwcVar = new zwc(this.r, this.s, this.w, this.x);
                } else {
                    zwcVar = null;
                }
                axcVar.e = zwcVar;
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
        axc axcVar = new axc(this, new Surface(surfaceTexture), this.d);
        this.e = axcVar;
        ywc ywcVar = this.a;
        ywcVar.e.add(axcVar);
        ywcVar.f = (axc[]) ywcVar.e.toArray(new axc[0]);
        ywcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        axc axcVar = this.e;
        this.e = null;
        if (axcVar != null) {
            ywc ywcVar = this.a;
            ywcVar.getClass();
            axcVar.c = false;
            ywcVar.e.remove(axcVar);
            ywcVar.f = (axc[]) ywcVar.e.toArray(new axc[0]);
            ywcVar.b.post(new roc(ywcVar, axcVar, (byte) 23));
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
        axc axcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (axcVar = this.e) != null && axcVar.d) {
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
        axc axcVar = this.e;
        if (axcVar != null) {
            axcVar.e = null;
            this.a.c();
        }
    }
}
