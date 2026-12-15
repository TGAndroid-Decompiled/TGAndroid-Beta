package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class toc extends TextureView implements TextureView.SurfaceTextureListener {
    public tpc a;
    public rj4 b;
    public final af9 c;
    public int d;
    public int e;
    public cib f;
    public soc h;
    public int n;
    public int r;
    public cn0 s;

    public toc(tpc tpcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = tpcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        af9 af9Var = this.c;
        af9Var.a = f;
        af9Var.b = f2;
        af9Var.c = f3;
        af9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        hn0 hn0Var;
        rj4 rj4Var = this.b;
        if (rj4Var == null || (hn0Var = rj4Var.J) == null) {
            return null;
        }
        synchronized (hn0Var.n) {
            if (!hn0Var.q) {
                return null;
            }
            return hn0Var.p;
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
            rj4 rj4Var = new rj4(surfaceTexture, new d3c(this, (byte) 10), this.f, this.s, i, i2);
            this.b = rj4Var;
            rj4Var.f(this.n, this.r);
            rj4 rj4Var2 = this.b;
            cn0 cn0Var = this.s;
            hn0 hn0Var = rj4Var2.J;
            if (hn0Var != null) {
                cn0 cn0Var2 = hn0Var.t;
                if (cn0Var2 != null && cn0Var2.m != null) {
                    cn0Var2.m = null;
                }
                hn0Var.t = cn0Var;
                if (cn0Var != null && cn0Var.m != hn0Var) {
                    cn0Var.m = hn0Var;
                    cn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                rj4 rj4Var3 = this.b;
                rj4Var3.getClass();
                rj4Var3.postRunnable(new nj4(rj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            soc socVar = this.h;
            if (socVar != null) {
                socVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            rj4Var.postRunnable(new pj4(rj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            rj4Var.postRunnable(new nj4(rj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new roc(this, (byte) 0));
        }
    }

    public void setDelegate(soc socVar) {
        this.h = socVar;
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            if (socVar == null) {
                rj4Var.c(null);
            } else {
                socVar.a(rj4Var);
            }
        }
    }

    public void setHDRInfo(cib cibVar) {
        this.f = cibVar;
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            rj4Var.postRunnable(new ri4(rj4Var, cibVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        rj4 rj4Var = this.b;
        if (rj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            hn0 hn0Var = rj4Var.J;
            if (hn0Var != null) {
                Matrix matrix2 = hn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix2);
                rj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
