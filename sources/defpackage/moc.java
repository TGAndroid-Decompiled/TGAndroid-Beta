package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class moc extends TextureView implements TextureView.SurfaceTextureListener {
    public mpc a;
    public pj4 b;
    public final xe9 c;
    public int d;
    public int e;
    public vhb f;
    public loc h;
    public int n;
    public int r;
    public cn0 s;

    public moc(mpc mpcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = mpcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        xe9 xe9Var = this.c;
        xe9Var.a = f;
        xe9Var.b = f2;
        xe9Var.c = f3;
        xe9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        hn0 hn0Var;
        pj4 pj4Var = this.b;
        if (pj4Var == null || (hn0Var = pj4Var.J) == null) {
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
            pj4 pj4Var = new pj4(surfaceTexture, new v2c(this, (byte) 10), this.f, this.s, i, i2);
            this.b = pj4Var;
            pj4Var.f(this.n, this.r);
            pj4 pj4Var2 = this.b;
            cn0 cn0Var = this.s;
            hn0 hn0Var = pj4Var2.J;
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
                pj4 pj4Var3 = this.b;
                pj4Var3.getClass();
                pj4Var3.postRunnable(new lj4(pj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            loc locVar = this.h;
            if (locVar != null) {
                locVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        pj4 pj4Var = this.b;
        if (pj4Var != null) {
            pj4Var.postRunnable(new nj4(pj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        pj4 pj4Var = this.b;
        if (pj4Var != null) {
            pj4Var.postRunnable(new lj4(pj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new koc(this, (byte) 0));
        }
    }

    public void setDelegate(loc locVar) {
        this.h = locVar;
        pj4 pj4Var = this.b;
        if (pj4Var != null) {
            if (locVar == null) {
                pj4Var.c(null);
            } else {
                locVar.a(pj4Var);
            }
        }
    }

    public void setHDRInfo(vhb vhbVar) {
        this.f = vhbVar;
        pj4 pj4Var = this.b;
        if (pj4Var != null) {
            pj4Var.postRunnable(new pi4(pj4Var, vhbVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        pj4 pj4Var = this.b;
        if (pj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            hn0 hn0Var = pj4Var.J;
            if (hn0Var != null) {
                Matrix matrix2 = hn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix2);
                pj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
