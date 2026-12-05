package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class amc extends TextureView implements TextureView.SurfaceTextureListener {
    public bnc a;
    public vi4 b;
    public final rc9 c;
    public int d;
    public int e;
    public kfb f;
    public zlc h;
    public int n;
    public int r;
    public rm0 s;

    public amc(bnc bncVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = bncVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        rc9 rc9Var = this.c;
        rc9Var.a = f;
        rc9Var.b = f2;
        rc9Var.c = f3;
        rc9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        wm0 wm0Var;
        vi4 vi4Var = this.b;
        if (vi4Var == null || (wm0Var = vi4Var.J) == null) {
            return null;
        }
        synchronized (wm0Var.n) {
            if (!wm0Var.q) {
                return null;
            }
            return wm0Var.p;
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
            vi4 vi4Var = new vi4(surfaceTexture, new t0c(this, (byte) 9), this.f, this.s, i, i2);
            this.b = vi4Var;
            vi4Var.f(this.n, this.r);
            vi4 vi4Var2 = this.b;
            rm0 rm0Var = this.s;
            wm0 wm0Var = vi4Var2.J;
            if (wm0Var != null) {
                rm0 rm0Var2 = wm0Var.t;
                if (rm0Var2 != null && rm0Var2.m != null) {
                    rm0Var2.m = null;
                }
                wm0Var.t = rm0Var;
                if (rm0Var != null && rm0Var.m != wm0Var) {
                    rm0Var.m = wm0Var;
                    rm0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                vi4 vi4Var3 = this.b;
                vi4Var3.getClass();
                vi4Var3.postRunnable(new si4(vi4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            zlc zlcVar = this.h;
            if (zlcVar != null) {
                zlcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            vi4Var.postRunnable(new ti4(vi4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            vi4Var.postRunnable(new si4(vi4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new pub(this, (byte) 23));
        }
    }

    public void setDelegate(zlc zlcVar) {
        this.h = zlcVar;
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            if (zlcVar == null) {
                vi4Var.c(null);
            } else {
                zlcVar.a(vi4Var);
            }
        }
    }

    public void setHDRInfo(kfb kfbVar) {
        this.f = kfbVar;
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            vi4Var.postRunnable(new vh4(vi4Var, kfbVar, (byte) 2));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            int width = getWidth();
            int height = getHeight();
            wm0 wm0Var = vi4Var.J;
            if (wm0Var != null) {
                Matrix matrix2 = wm0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                wm0Var.c(matrix2);
                vi4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
