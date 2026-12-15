package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class qh8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final cn0 b;
    public final uh8 c;

    public qh8(uh8 uh8Var, boolean z, cn0 cn0Var) {
        this.c = uh8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        uh8 uh8Var = this.c;
        TextureView textureView = uh8Var.j0;
        if (uh8Var.m0 == null && surfaceTexture != null) {
            sj4 sj4Var = new sj4(surfaceTexture, uh8Var.D0, uh8Var.I0, uh8Var.x0, this.a, this.b, i, i2);
            uh8Var.m0 = sj4Var;
            if (!this.a) {
                sj4Var.f(uh8Var.K0, uh8Var.L0);
                sj4 sj4Var2 = uh8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                hn0 hn0Var = sj4Var2.J;
                if (hn0Var != null) {
                    Matrix matrix = hn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    hn0Var.c(matrix);
                    sj4Var2.b(false, false, false);
                }
            }
            uh8Var.m0.c(uh8Var);
            sj4 sj4Var3 = uh8Var.m0;
            sj4Var3.getClass();
            sj4Var3.postRunnable(new oj4(sj4Var3, i, i2, (byte) 1));
            uh8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        uh8 uh8Var = this.c;
        sj4 sj4Var = uh8Var.m0;
        if (sj4Var != null) {
            sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
            uh8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        uh8 uh8Var = this.c;
        sj4 sj4Var = uh8Var.m0;
        if (sj4Var != null) {
            sj4Var.postRunnable(new oj4(sj4Var, i, i2, (byte) 1));
            uh8Var.m0.b(false, true, false);
            uh8Var.m0.postRunnable(new j28(this, (byte) 20));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
