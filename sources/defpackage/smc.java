package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class smc extends TextureView implements TextureView.SurfaceTextureListener {
    public tnc a;
    public cj4 b;
    public final vd9 c;
    public int d;
    public int e;
    public jgb f;
    public rmc h;
    public int n;
    public int r;
    public cn0 s;

    public smc(tnc tncVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = tncVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        vd9 vd9Var = this.c;
        vd9Var.a = f;
        vd9Var.b = f2;
        vd9Var.c = f3;
        vd9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        hn0 hn0Var;
        cj4 cj4Var = this.b;
        if (cj4Var == null || (hn0Var = cj4Var.J) == null) {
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
            cj4 cj4Var = new cj4(surfaceTexture, new cyb(this, (byte) 11), this.f, this.s, i, i2);
            this.b = cj4Var;
            cj4Var.f(this.n, this.r);
            cj4 cj4Var2 = this.b;
            cn0 cn0Var = this.s;
            hn0 hn0Var = cj4Var2.J;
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
                cj4 cj4Var3 = this.b;
                cj4Var3.getClass();
                cj4Var3.postRunnable(new zi4(cj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            rmc rmcVar = this.h;
            if (rmcVar != null) {
                rmcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        cj4 cj4Var = this.b;
        if (cj4Var != null) {
            cj4Var.postRunnable(new aj4(cj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        cj4 cj4Var = this.b;
        if (cj4Var != null) {
            cj4Var.postRunnable(new zi4(cj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new hub(this, (byte) 27));
        }
    }

    public void setDelegate(rmc rmcVar) {
        this.h = rmcVar;
        cj4 cj4Var = this.b;
        if (cj4Var != null) {
            if (rmcVar == null) {
                cj4Var.c(null);
            } else {
                rmcVar.a(cj4Var);
            }
        }
    }

    public void setHDRInfo(jgb jgbVar) {
        this.f = jgbVar;
        cj4 cj4Var = this.b;
        if (cj4Var != null) {
            cj4Var.postRunnable(new ci4(cj4Var, jgbVar, (byte) 3));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        cj4 cj4Var = this.b;
        if (cj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            hn0 hn0Var = cj4Var.J;
            if (hn0Var != null) {
                Matrix matrix2 = hn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix2);
                cj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
