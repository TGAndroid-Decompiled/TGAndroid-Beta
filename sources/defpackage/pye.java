package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class pye extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final mye[] y = new mye[3];
    public final mye a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public oye e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public pye(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        mye[] myeVarArr = y;
        if (myeVarArr[i] == null) {
            myeVarArr[i] = new mye(context.getApplicationContext(), i);
        }
        mye myeVar = myeVarArr[i];
        this.a = myeVar;
        myeVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        nye nyeVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                oye oyeVar = this.e;
                if (z) {
                    nyeVar = new nye(this.r, this.s, this.w, this.x);
                } else {
                    nyeVar = null;
                }
                oyeVar.e = nyeVar;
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
        oye oyeVar = new oye(this, new Surface(surfaceTexture), this.d);
        this.e = oyeVar;
        mye myeVar = this.a;
        myeVar.e.add(oyeVar);
        myeVar.f = (oye[]) myeVar.e.toArray(new oye[0]);
        myeVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        oye oyeVar = this.e;
        this.e = null;
        if (oyeVar != null) {
            mye myeVar = this.a;
            myeVar.getClass();
            oyeVar.c = false;
            myeVar.e.remove(oyeVar);
            myeVar.f = (oye[]) myeVar.e.toArray(new oye[0]);
            myeVar.b.post(new lse(myeVar, oyeVar, (byte) 18));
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
        oye oyeVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (oyeVar = this.e) != null && oyeVar.d) {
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
        oye oyeVar = this.e;
        if (oyeVar != null) {
            oyeVar.e = null;
            this.a.c();
        }
    }
}
