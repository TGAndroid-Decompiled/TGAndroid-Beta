package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class udf extends TextureView implements TextureView.SurfaceTextureListener {
    public yff a;
    public mk4 b;
    public final ag9 c;
    public int d;
    public int e;
    public eib f;
    public tdf h;
    public int n;
    public int r;
    public tn0 s;

    public udf(yff yffVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = yffVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        ag9 ag9Var = this.c;
        ag9Var.a = f;
        ag9Var.b = f2;
        ag9Var.c = f3;
        ag9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yn0 yn0Var;
        mk4 mk4Var = this.b;
        if (mk4Var == null || (yn0Var = mk4Var.M) == null) {
            return null;
        }
        synchronized (yn0Var.n) {
            if (!yn0Var.q) {
                return null;
            }
            return yn0Var.p;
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
            mk4 mk4Var = new mk4(surfaceTexture, new tlb(this, (byte) 26), this.f, this.s, i, i2);
            this.b = mk4Var;
            mk4Var.f(this.n, this.r);
            mk4 mk4Var2 = this.b;
            tn0 tn0Var = this.s;
            yn0 yn0Var = mk4Var2.M;
            if (yn0Var != null) {
                tn0 tn0Var2 = yn0Var.t;
                if (tn0Var2 != null && tn0Var2.m != null) {
                    tn0Var2.m = null;
                }
                yn0Var.t = tn0Var;
                if (tn0Var != null && tn0Var.m != yn0Var) {
                    tn0Var.m = yn0Var;
                    tn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                mk4 mk4Var3 = this.b;
                mk4Var3.getClass();
                mk4Var3.postRunnable(new jk4(mk4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            tdf tdfVar = this.h;
            if (tdfVar != null) {
                tdfVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mk4 mk4Var = this.b;
        if (mk4Var != null) {
            mk4Var.postRunnable(new kk4(mk4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        mk4 mk4Var = this.b;
        if (mk4Var != null) {
            mk4Var.postRunnable(new jk4(mk4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new axe(this, (byte) 21));
        }
    }

    public void setDelegate(tdf tdfVar) {
        this.h = tdfVar;
        mk4 mk4Var = this.b;
        if (mk4Var != null) {
            if (tdfVar == null) {
                mk4Var.c(null);
            } else {
                tdfVar.a(mk4Var);
            }
        }
    }

    public void setHDRInfo(eib eibVar) {
        this.f = eibVar;
        mk4 mk4Var = this.b;
        if (mk4Var != null) {
            mk4Var.postRunnable(new nj4(mk4Var, eibVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        mk4 mk4Var = this.b;
        if (mk4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yn0 yn0Var = mk4Var.M;
            if (yn0Var != null) {
                Matrix matrix2 = yn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yn0Var.c(matrix2);
                mk4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
