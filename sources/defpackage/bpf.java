package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class bpf extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final yof[] y = new yof[3];
    public final yof a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public apf e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public bpf(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        yof[] yofVarArr = y;
        if (yofVarArr[i] == null) {
            yofVarArr[i] = new yof(context.getApplicationContext(), i);
        }
        yof yofVar = yofVarArr[i];
        this.a = yofVar;
        yofVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        zof zofVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                apf apfVar = this.e;
                if (z) {
                    zofVar = new zof(this.r, this.s, this.w, this.x);
                } else {
                    zofVar = null;
                }
                apfVar.e = zofVar;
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
        apf apfVar = new apf(this, new Surface(surfaceTexture), this.d);
        this.e = apfVar;
        yof yofVar = this.a;
        yofVar.e.add(apfVar);
        yofVar.f = (apf[]) yofVar.e.toArray(new apf[0]);
        yofVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        apf apfVar = this.e;
        this.e = null;
        if (apfVar != null) {
            yof yofVar = this.a;
            yofVar.getClass();
            apfVar.c = false;
            yofVar.e.remove(apfVar);
            yofVar.f = (apf[]) yofVar.e.toArray(new apf[0]);
            yofVar.b.post(new qkf(yofVar, apfVar, (byte) 15));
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
        apf apfVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (apfVar = this.e) != null && apfVar.d) {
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
        apf apfVar = this.e;
        if (apfVar != null) {
            apfVar.e = null;
            this.a.c();
        }
    }
}
