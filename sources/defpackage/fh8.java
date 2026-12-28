package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class fh8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tn0 b;
    public final kh8 c;

    public fh8(kh8 kh8Var, boolean z, tn0 tn0Var) {
        this.c = kh8Var;
        this.a = z;
        this.b = tn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        kh8 kh8Var = this.c;
        TextureView textureView = kh8Var.m0;
        if (kh8Var.p0 == null && surfaceTexture != null) {
            lk4 lk4Var = new lk4(surfaceTexture, kh8Var.G0, kh8Var.L0, kh8Var.A0, this.a, this.b, i, i2);
            kh8Var.p0 = lk4Var;
            if (!this.a) {
                lk4Var.f(kh8Var.N0, kh8Var.O0);
                lk4 lk4Var2 = kh8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yn0 yn0Var = lk4Var2.M;
                if (yn0Var != null) {
                    Matrix matrix = yn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yn0Var.c(matrix);
                    lk4Var2.b(false, false, false);
                }
            }
            kh8Var.p0.c(kh8Var);
            lk4 lk4Var3 = kh8Var.p0;
            lk4Var3.getClass();
            lk4Var3.postRunnable(new ik4(lk4Var3, i, i2, (byte) 1));
            kh8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kh8 kh8Var = this.c;
        lk4 lk4Var = kh8Var.p0;
        if (lk4Var != null) {
            lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
            kh8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        kh8 kh8Var = this.c;
        lk4 lk4Var = kh8Var.p0;
        if (lk4Var != null) {
            lk4Var.postRunnable(new ik4(lk4Var, i, i2, (byte) 1));
            kh8Var.p0.b(false, true, false);
            kh8Var.p0.postRunnable(new su7(this, (byte) 29));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
