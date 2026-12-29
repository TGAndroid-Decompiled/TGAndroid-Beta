package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class vsf extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final ssf[] y = new ssf[3];
    public final ssf a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public usf e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public vsf(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        ssf[] ssfVarArr = y;
        if (ssfVarArr[i] == null) {
            ssfVarArr[i] = new ssf(context.getApplicationContext(), i);
        }
        ssf ssfVar = ssfVarArr[i];
        this.a = ssfVar;
        ssfVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        tsf tsfVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                usf usfVar = this.e;
                if (z) {
                    tsfVar = new tsf(this.r, this.s, this.w, this.x);
                } else {
                    tsfVar = null;
                }
                usfVar.e = tsfVar;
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
        usf usfVar = new usf(this, new Surface(surfaceTexture), this.d);
        this.e = usfVar;
        ssf ssfVar = this.a;
        ssfVar.e.add(usfVar);
        ssfVar.f = (usf[]) ssfVar.e.toArray(new usf[0]);
        ssfVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        usf usfVar = this.e;
        this.e = null;
        if (usfVar != null) {
            ssf ssfVar = this.a;
            ssfVar.getClass();
            usfVar.c = false;
            ssfVar.e.remove(usfVar);
            ssfVar.f = (usf[]) ssfVar.e.toArray(new usf[0]);
            ssfVar.b.post(new lkf(ssfVar, usfVar, (byte) 22));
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
        usf usfVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (usfVar = this.e) != null && usfVar.d) {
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
        usf usfVar = this.e;
        if (usfVar != null) {
            usfVar.e = null;
            this.a.c();
        }
    }
}
