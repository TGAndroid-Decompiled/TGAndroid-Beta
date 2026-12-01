package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class cxc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final zwc[] y = new zwc[3];
    public final zwc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public bxc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public cxc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        zwc[] zwcVarArr = y;
        if (zwcVarArr[i] == null) {
            zwcVarArr[i] = new zwc(context.getApplicationContext(), i);
        }
        zwc zwcVar = zwcVarArr[i];
        this.a = zwcVar;
        zwcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        axc axcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                bxc bxcVar = this.e;
                if (z) {
                    axcVar = new axc(this.r, this.s, this.w, this.x);
                } else {
                    axcVar = null;
                }
                bxcVar.e = axcVar;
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
        bxc bxcVar = new bxc(this, new Surface(surfaceTexture), this.d);
        this.e = bxcVar;
        zwc zwcVar = this.a;
        zwcVar.e.add(bxcVar);
        zwcVar.f = (bxc[]) zwcVar.e.toArray(new bxc[0]);
        zwcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        bxc bxcVar = this.e;
        this.e = null;
        if (bxcVar != null) {
            zwc zwcVar = this.a;
            zwcVar.getClass();
            bxcVar.c = false;
            zwcVar.e.remove(bxcVar);
            zwcVar.f = (bxc[]) zwcVar.e.toArray(new bxc[0]);
            zwcVar.b.post(new olc(zwcVar, bxcVar, (byte) 24));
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
        bxc bxcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (bxcVar = this.e) != null && bxcVar.d) {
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
        bxc bxcVar = this.e;
        if (bxcVar != null) {
            bxcVar.e = null;
            this.a.c();
        }
    }
}
