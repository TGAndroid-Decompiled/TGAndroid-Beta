package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ojc extends TextureView implements TextureView.SurfaceTextureListener {
    public okc a;
    public rh4 b;
    public final qa9 c;
    public int d;
    public int e;
    public bdb f;
    public njc h;
    public int n;
    public int r;
    public em0 s;

    public ojc(okc okcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = okcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        qa9 qa9Var = this.c;
        qa9Var.a = f;
        qa9Var.b = f2;
        qa9Var.c = f3;
        qa9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        jm0 jm0Var;
        rh4 rh4Var = this.b;
        if (rh4Var == null || (jm0Var = rh4Var.J) == null) {
            return null;
        }
        synchronized (jm0Var.n) {
            if (!jm0Var.q) {
                return null;
            }
            return jm0Var.p;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b == null && surfaceTexture != null && this.a != null) {
            rh4 rh4Var = new rh4(surfaceTexture, new yxb(this, (byte) 10), this.f, this.s, i, i2);
            this.b = rh4Var;
            rh4Var.f(this.n, this.r);
            rh4 rh4Var2 = this.b;
            em0 em0Var = this.s;
            jm0 jm0Var = rh4Var2.J;
            if (jm0Var != null) {
                em0 em0Var2 = jm0Var.t;
                if (em0Var2 != null && em0Var2.m != null) {
                    em0Var2.m = null;
                }
                jm0Var.t = em0Var;
                if (em0Var != null && em0Var.m != jm0Var) {
                    em0Var.m = jm0Var;
                    em0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                rh4 rh4Var3 = this.b;
                rh4Var3.getClass();
                rh4Var3.postRunnable(new nh4(rh4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            njc njcVar = this.h;
            if (njcVar != null) {
                njcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        rh4 rh4Var = this.b;
        if (rh4Var != null) {
            rh4Var.postRunnable(new ph4(rh4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        rh4 rh4Var = this.b;
        if (rh4Var != null) {
            rh4Var.postRunnable(new nh4(rh4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new ixb(this, (byte) 17));
        }
    }

    public void setDelegate(njc njcVar) {
        this.h = njcVar;
        rh4 rh4Var = this.b;
        if (rh4Var != null) {
            if (njcVar == null) {
                rh4Var.c(null);
            } else {
                njcVar.a(rh4Var);
            }
        }
    }

    public void setHDRInfo(bdb bdbVar) {
        this.f = bdbVar;
        rh4 rh4Var = this.b;
        if (rh4Var != null) {
            rh4Var.postRunnable(new oh4(rh4Var, bdbVar, (byte) 0));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        rh4 rh4Var = this.b;
        if (rh4Var != null) {
            int width = getWidth();
            int height = getHeight();
            jm0 jm0Var = rh4Var.J;
            if (jm0Var != null) {
                Matrix matrix2 = jm0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                jm0Var.c(matrix2);
                rh4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
