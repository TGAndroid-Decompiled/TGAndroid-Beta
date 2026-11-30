package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ec8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tl0 b;
    public final hc8 c;

    public ec8(hc8 hc8Var, boolean z, tl0 tl0Var) {
        this.c = hc8Var;
        this.a = z;
        this.b = tl0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        hc8 hc8Var = this.c;
        TextureView textureView = hc8Var.j0;
        if (hc8Var.m0 == null && surfaceTexture != null) {
            ug4 ug4Var = new ug4(surfaceTexture, hc8Var.D0, hc8Var.I0, hc8Var.x0, this.a, this.b, i, i2);
            hc8Var.m0 = ug4Var;
            if (!this.a) {
                ug4Var.f(hc8Var.K0, hc8Var.L0);
                ug4 ug4Var2 = hc8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yl0 yl0Var = ug4Var2.J;
                if (yl0Var != null) {
                    Matrix matrix = yl0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yl0Var.c(matrix);
                    ug4Var2.b(false, false, false);
                }
            }
            hc8Var.m0.c(hc8Var);
            ug4 ug4Var3 = hc8Var.m0;
            ug4Var3.getClass();
            ug4Var3.postRunnable(new rg4(ug4Var3, i, i2, (byte) 1));
            hc8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        hc8 hc8Var = this.c;
        ug4 ug4Var = hc8Var.m0;
        if (ug4Var != null) {
            ug4Var.postRunnable(new sg4(ug4Var, (byte) 0));
            hc8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        hc8 hc8Var = this.c;
        ug4 ug4Var = hc8Var.m0;
        if (ug4Var != null) {
            ug4Var.postRunnable(new rg4(ug4Var, i, i2, (byte) 1));
            hc8Var.m0.b(false, true, false);
            hc8Var.m0.postRunnable(new a68(this, (byte) 7));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
