package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class oh8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final cn0 b;
    public final sh8 c;

    public oh8(sh8 sh8Var, boolean z, cn0 cn0Var) {
        this.c = sh8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        sh8 sh8Var = this.c;
        TextureView textureView = sh8Var.j0;
        if (sh8Var.m0 == null && surfaceTexture != null) {
            sj4 sj4Var = new sj4(surfaceTexture, sh8Var.D0, sh8Var.I0, sh8Var.x0, this.a, this.b, i, i2);
            sh8Var.m0 = sj4Var;
            if (!this.a) {
                sj4Var.f(sh8Var.K0, sh8Var.L0);
                sj4 sj4Var2 = sh8Var.m0;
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
            sh8Var.m0.c(sh8Var);
            sj4 sj4Var3 = sh8Var.m0;
            sj4Var3.getClass();
            sj4Var3.postRunnable(new oj4(sj4Var3, i, i2, (byte) 1));
            sh8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        sh8 sh8Var = this.c;
        sj4 sj4Var = sh8Var.m0;
        if (sj4Var != null) {
            sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
            sh8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        sh8 sh8Var = this.c;
        sj4 sj4Var = sh8Var.m0;
        if (sj4Var != null) {
            sj4Var.postRunnable(new oj4(sj4Var, i, i2, (byte) 1));
            sh8Var.m0.b(false, true, false);
            sh8Var.m0.postRunnable(new j38(this, (byte) 19));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
