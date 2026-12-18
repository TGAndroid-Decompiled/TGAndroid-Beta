package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class ucd extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final rcd[] y = new rcd[3];
    public final rcd a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public tcd e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public ucd(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        rcd[] rcdVarArr = y;
        if (rcdVarArr[i] == null) {
            rcdVarArr[i] = new rcd(context.getApplicationContext(), i);
        }
        rcd rcdVar = rcdVarArr[i];
        this.a = rcdVar;
        rcdVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        scd scdVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                tcd tcdVar = this.e;
                if (z) {
                    scdVar = new scd(this.r, this.s, this.w, this.x);
                } else {
                    scdVar = null;
                }
                tcdVar.e = scdVar;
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
        tcd tcdVar = new tcd(this, new Surface(surfaceTexture), this.d);
        this.e = tcdVar;
        rcd rcdVar = this.a;
        rcdVar.e.add(tcdVar);
        rcdVar.f = (tcd[]) rcdVar.e.toArray(new tcd[0]);
        rcdVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        tcd tcdVar = this.e;
        this.e = null;
        if (tcdVar != null) {
            rcd rcdVar = this.a;
            rcdVar.getClass();
            tcdVar.c = false;
            rcdVar.e.remove(tcdVar);
            rcdVar.f = (tcd[]) rcdVar.e.toArray(new tcd[0]);
            rcdVar.b.post(new mad(rcdVar, tcdVar, (byte) 7));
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
        tcd tcdVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (tcdVar = this.e) != null && tcdVar.d) {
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
        tcd tcdVar = this.e;
        if (tcdVar != null) {
            tcdVar.e = null;
            this.a.c();
        }
    }
}
