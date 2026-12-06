package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class hmc extends TextureView implements TextureView.SurfaceTextureListener {
    public inc a;
    public zi4 b;
    public final zc9 c;
    public int d;
    public int e;
    public tfb f;
    public gmc h;
    public int n;
    public int r;
    public wm0 s;

    public hmc(inc incVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = incVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        zc9 zc9Var = this.c;
        zc9Var.a = f;
        zc9Var.b = f2;
        zc9Var.c = f3;
        zc9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        bn0 bn0Var;
        zi4 zi4Var = this.b;
        if (zi4Var == null || (bn0Var = zi4Var.J) == null) {
            return null;
        }
        synchronized (bn0Var.n) {
            if (!bn0Var.q) {
                return null;
            }
            return bn0Var.p;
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
            zi4 zi4Var = new zi4(surfaceTexture, new a1c(this, (byte) 9), this.f, this.s, i, i2);
            this.b = zi4Var;
            zi4Var.f(this.n, this.r);
            zi4 zi4Var2 = this.b;
            wm0 wm0Var = this.s;
            bn0 bn0Var = zi4Var2.J;
            if (bn0Var != null) {
                wm0 wm0Var2 = bn0Var.t;
                if (wm0Var2 != null && wm0Var2.m != null) {
                    wm0Var2.m = null;
                }
                bn0Var.t = wm0Var;
                if (wm0Var != null && wm0Var.m != bn0Var) {
                    wm0Var.m = bn0Var;
                    wm0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                zi4 zi4Var3 = this.b;
                zi4Var3.getClass();
                zi4Var3.postRunnable(new wi4(zi4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            gmc gmcVar = this.h;
            if (gmcVar != null) {
                gmcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zi4 zi4Var = this.b;
        if (zi4Var != null) {
            zi4Var.postRunnable(new xi4(zi4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zi4 zi4Var = this.b;
        if (zi4Var != null) {
            zi4Var.postRunnable(new wi4(zi4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new wub(this, (byte) 23));
        }
    }

    public void setDelegate(gmc gmcVar) {
        this.h = gmcVar;
        zi4 zi4Var = this.b;
        if (zi4Var != null) {
            if (gmcVar == null) {
                zi4Var.c(null);
            } else {
                gmcVar.a(zi4Var);
            }
        }
    }

    public void setHDRInfo(tfb tfbVar) {
        this.f = tfbVar;
        zi4 zi4Var = this.b;
        if (zi4Var != null) {
            zi4Var.postRunnable(new zh4(zi4Var, tfbVar, (byte) 2));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        zi4 zi4Var = this.b;
        if (zi4Var != null) {
            int width = getWidth();
            int height = getHeight();
            bn0 bn0Var = zi4Var.J;
            if (bn0Var != null) {
                Matrix matrix2 = bn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                bn0Var.c(matrix2);
                zi4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
