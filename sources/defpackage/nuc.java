package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class nuc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final kuc[] y = new kuc[3];
    public final kuc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public muc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public nuc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        kuc[] kucVarArr = y;
        if (kucVarArr[i] == null) {
            kucVarArr[i] = new kuc(context.getApplicationContext(), i);
        }
        kuc kucVar = kucVarArr[i];
        this.a = kucVar;
        kucVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        luc lucVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                muc mucVar = this.e;
                if (z) {
                    lucVar = new luc(this.r, this.s, this.w, this.x);
                } else {
                    lucVar = null;
                }
                mucVar.e = lucVar;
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
        muc mucVar = new muc(this, new Surface(surfaceTexture), this.d);
        this.e = mucVar;
        kuc kucVar = this.a;
        kucVar.e.add(mucVar);
        kucVar.f = (muc[]) kucVar.e.toArray(new muc[0]);
        kucVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        muc mucVar = this.e;
        this.e = null;
        if (mucVar != null) {
            kuc kucVar = this.a;
            kucVar.getClass();
            mucVar.c = false;
            kucVar.e.remove(mucVar);
            kucVar.f = (muc[]) kucVar.e.toArray(new muc[0]);
            kucVar.b.post(new fmc(kucVar, mucVar, (byte) 22));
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
        muc mucVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (mucVar = this.e) != null && mucVar.d) {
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
        muc mucVar = this.e;
        if (mucVar != null) {
            mucVar.e = null;
            this.a.c();
        }
    }
}
