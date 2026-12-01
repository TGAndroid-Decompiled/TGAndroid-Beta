package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class hd8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final em0 b;
    public final ld8 c;

    public hd8(ld8 ld8Var, boolean z, em0 em0Var) {
        this.c = ld8Var;
        this.a = z;
        this.b = em0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ld8 ld8Var = this.c;
        TextureView textureView = ld8Var.j0;
        if (ld8Var.m0 == null && surfaceTexture != null) {
            rh4 rh4Var = new rh4(surfaceTexture, ld8Var.D0, ld8Var.I0, ld8Var.x0, this.a, this.b, i, i2);
            ld8Var.m0 = rh4Var;
            if (!this.a) {
                rh4Var.f(ld8Var.K0, ld8Var.L0);
                rh4 rh4Var2 = ld8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                jm0 jm0Var = rh4Var2.J;
                if (jm0Var != null) {
                    Matrix matrix = jm0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    jm0Var.c(matrix);
                    rh4Var2.b(false, false, false);
                }
            }
            ld8Var.m0.c(ld8Var);
            rh4 rh4Var3 = ld8Var.m0;
            rh4Var3.getClass();
            rh4Var3.postRunnable(new nh4(rh4Var3, i, i2, (byte) 1));
            ld8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ld8 ld8Var = this.c;
        rh4 rh4Var = ld8Var.m0;
        if (rh4Var != null) {
            rh4Var.postRunnable(new ph4(rh4Var, (byte) 0));
            ld8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ld8 ld8Var = this.c;
        rh4 rh4Var = ld8Var.m0;
        if (rh4Var != null) {
            rh4Var.postRunnable(new nh4(rh4Var, i, i2, (byte) 1));
            ld8Var.m0.b(false, true, false);
            ld8Var.m0.postRunnable(new a78(this, (byte) 8));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
