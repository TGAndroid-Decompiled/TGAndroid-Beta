package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class voc extends TextureView implements TextureView.SurfaceTextureListener {
    public vpc a;
    public sj4 b;
    public final bf9 c;
    public int d;
    public int e;
    public fib f;
    public uoc h;
    public int n;
    public int r;
    public cn0 s;

    public voc(vpc vpcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = vpcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        bf9 bf9Var = this.c;
        bf9Var.a = f;
        bf9Var.b = f2;
        bf9Var.c = f3;
        bf9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        hn0 hn0Var;
        sj4 sj4Var = this.b;
        if (sj4Var == null || (hn0Var = sj4Var.J) == null) {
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
            sj4 sj4Var = new sj4(surfaceTexture, new f3c(this, (byte) 10), this.f, this.s, i, i2);
            this.b = sj4Var;
            sj4Var.f(this.n, this.r);
            sj4 sj4Var2 = this.b;
            cn0 cn0Var = this.s;
            hn0 hn0Var = sj4Var2.J;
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
                sj4 sj4Var3 = this.b;
                sj4Var3.getClass();
                sj4Var3.postRunnable(new oj4(sj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            uoc uocVar = this.h;
            if (uocVar != null) {
                uocVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new oj4(sj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new toc(this, (byte) 0));
        }
    }

    public void setDelegate(uoc uocVar) {
        this.h = uocVar;
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            if (uocVar == null) {
                sj4Var.c(null);
            } else {
                uocVar.a(sj4Var);
            }
        }
    }

    public void setHDRInfo(fib fibVar) {
        this.f = fibVar;
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new si4(sj4Var, fibVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            hn0 hn0Var = sj4Var.J;
            if (hn0Var != null) {
                Matrix matrix2 = hn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix2);
                sj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
