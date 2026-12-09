package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class cnc extends TextureView implements TextureView.SurfaceTextureListener {
    public doc a;
    public dj4 b;
    public final ee9 c;
    public int d;
    public int e;
    public ogb f;
    public bnc h;
    public int n;
    public int r;
    public bn0 s;

    public cnc(doc docVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = docVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        ee9 ee9Var = this.c;
        ee9Var.a = f;
        ee9Var.b = f2;
        ee9Var.c = f3;
        ee9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        gn0 gn0Var;
        dj4 dj4Var = this.b;
        if (dj4Var == null || (gn0Var = dj4Var.J) == null) {
            return null;
        }
        synchronized (gn0Var.n) {
            if (!gn0Var.q) {
                return null;
            }
            return gn0Var.p;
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
            dj4 dj4Var = new dj4(surfaceTexture, new j1c(this, (byte) 10), this.f, this.s, i, i2);
            this.b = dj4Var;
            dj4Var.f(this.n, this.r);
            dj4 dj4Var2 = this.b;
            bn0 bn0Var = this.s;
            gn0 gn0Var = dj4Var2.J;
            if (gn0Var != null) {
                bn0 bn0Var2 = gn0Var.t;
                if (bn0Var2 != null && bn0Var2.m != null) {
                    bn0Var2.m = null;
                }
                gn0Var.t = bn0Var;
                if (bn0Var != null && bn0Var.m != gn0Var) {
                    bn0Var.m = gn0Var;
                    bn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                dj4 dj4Var3 = this.b;
                dj4Var3.getClass();
                dj4Var3.postRunnable(new aj4(dj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            bnc bncVar = this.h;
            if (bncVar != null) {
                bncVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        dj4 dj4Var = this.b;
        if (dj4Var != null) {
            dj4Var.postRunnable(new bj4(dj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        dj4 dj4Var = this.b;
        if (dj4Var != null) {
            dj4Var.postRunnable(new aj4(dj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new psb(this, (byte) 29));
        }
    }

    public void setDelegate(bnc bncVar) {
        this.h = bncVar;
        dj4 dj4Var = this.b;
        if (dj4Var != null) {
            if (bncVar == null) {
                dj4Var.c(null);
            } else {
                bncVar.a(dj4Var);
            }
        }
    }

    public void setHDRInfo(ogb ogbVar) {
        this.f = ogbVar;
        dj4 dj4Var = this.b;
        if (dj4Var != null) {
            dj4Var.postRunnable(new di4(dj4Var, ogbVar, (byte) 3));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        dj4 dj4Var = this.b;
        if (dj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            gn0 gn0Var = dj4Var.J;
            if (gn0Var != null) {
                Matrix matrix2 = gn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                gn0Var.c(matrix2);
                dj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
