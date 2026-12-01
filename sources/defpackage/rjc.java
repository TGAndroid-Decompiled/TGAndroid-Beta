package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class rjc extends TextureView implements TextureView.SurfaceTextureListener {
    public rkc a;
    public qh4 b;
    public final ra9 c;
    public int d;
    public int e;
    public cdb f;
    public qjc h;
    public int n;
    public int r;
    public em0 s;

    public rjc(rkc rkcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = rkcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        ra9 ra9Var = this.c;
        ra9Var.a = f;
        ra9Var.b = f2;
        ra9Var.c = f3;
        ra9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        jm0 jm0Var;
        qh4 qh4Var = this.b;
        if (qh4Var == null || (jm0Var = qh4Var.J) == null) {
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
            qh4 qh4Var = new qh4(surfaceTexture, new lyb(this, (byte) 9), this.f, this.s, i, i2);
            this.b = qh4Var;
            qh4Var.f(this.n, this.r);
            qh4 qh4Var2 = this.b;
            em0 em0Var = this.s;
            jm0 jm0Var = qh4Var2.J;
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
                qh4 qh4Var3 = this.b;
                qh4Var3.getClass();
                qh4Var3.postRunnable(new mh4(qh4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            qjc qjcVar = this.h;
            if (qjcVar != null) {
                qjcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        qh4 qh4Var = this.b;
        if (qh4Var != null) {
            qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        qh4 qh4Var = this.b;
        if (qh4Var != null) {
            qh4Var.postRunnable(new mh4(qh4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new hxb(this, (byte) 19));
        }
    }

    public void setDelegate(qjc qjcVar) {
        this.h = qjcVar;
        qh4 qh4Var = this.b;
        if (qh4Var != null) {
            if (qjcVar == null) {
                qh4Var.c(null);
            } else {
                qjcVar.a(qh4Var);
            }
        }
    }

    public void setHDRInfo(cdb cdbVar) {
        this.f = cdbVar;
        qh4 qh4Var = this.b;
        if (qh4Var != null) {
            qh4Var.postRunnable(new nh4(qh4Var, cdbVar, (byte) 0));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        qh4 qh4Var = this.b;
        if (qh4Var != null) {
            int width = getWidth();
            int height = getHeight();
            jm0 jm0Var = qh4Var.J;
            if (jm0Var != null) {
                Matrix matrix2 = jm0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                jm0Var.c(matrix2);
                qh4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
