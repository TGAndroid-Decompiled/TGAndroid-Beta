package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class j0d extends TextureView implements TextureView.SurfaceTextureListener {
    public m2d a;
    public ko4 b;
    public final sn9 c;
    public int d;
    public int e;
    public asb f;
    public i0d h;
    public int n;
    public int r;
    public to0 s;

    public j0d(m2d m2dVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = m2dVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        sn9 sn9Var = this.c;
        sn9Var.a = f;
        sn9Var.b = f2;
        sn9Var.c = f3;
        sn9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yo0 yo0Var;
        ko4 ko4Var = this.b;
        if (ko4Var == null || (yo0Var = ko4Var.M) == null) {
            return null;
        }
        synchronized (yo0Var.n) {
            if (!yo0Var.q) {
                return null;
            }
            return yo0Var.p;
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
            ko4 ko4Var = new ko4(surfaceTexture, new jzb(this, (byte) 22), this.f, this.s, i, i2);
            this.b = ko4Var;
            ko4Var.f(this.n, this.r);
            ko4 ko4Var2 = this.b;
            to0 to0Var = this.s;
            yo0 yo0Var = ko4Var2.M;
            if (yo0Var != null) {
                to0 to0Var2 = yo0Var.t;
                if (to0Var2 != null && to0Var2.m != null) {
                    to0Var2.m = null;
                }
                yo0Var.t = to0Var;
                if (to0Var != null && to0Var.m != yo0Var) {
                    to0Var.m = yo0Var;
                    to0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                ko4 ko4Var3 = this.b;
                ko4Var3.getClass();
                ko4Var3.postRunnable(new ho4(ko4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            i0d i0dVar = this.h;
            if (i0dVar != null) {
                i0dVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ko4 ko4Var = this.b;
        if (ko4Var != null) {
            ko4Var.postRunnable(new io4(ko4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ko4 ko4Var = this.b;
        if (ko4Var != null) {
            ko4Var.postRunnable(new ho4(ko4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new bpc(this, (byte) 11));
        }
    }

    public void setDelegate(i0d i0dVar) {
        this.h = i0dVar;
        ko4 ko4Var = this.b;
        if (ko4Var != null) {
            if (i0dVar == null) {
                ko4Var.c(null);
            } else {
                i0dVar.a(ko4Var);
            }
        }
    }

    public void setHDRInfo(asb asbVar) {
        this.f = asbVar;
        ko4 ko4Var = this.b;
        if (ko4Var != null) {
            ko4Var.postRunnable(new ln4(ko4Var, asbVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        ko4 ko4Var = this.b;
        if (ko4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yo0 yo0Var = ko4Var.M;
            if (yo0Var != null) {
                Matrix matrix2 = yo0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yo0Var.c(matrix2);
                ko4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
