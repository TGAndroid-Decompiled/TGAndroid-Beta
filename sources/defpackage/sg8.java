package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class sg8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final bn0 b;
    public final wg8 c;

    public sg8(wg8 wg8Var, boolean z, bn0 bn0Var) {
        this.c = wg8Var;
        this.a = z;
        this.b = bn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        wg8 wg8Var = this.c;
        TextureView textureView = wg8Var.j0;
        if (wg8Var.m0 == null && surfaceTexture != null) {
            dj4 dj4Var = new dj4(surfaceTexture, wg8Var.D0, wg8Var.I0, wg8Var.x0, this.a, this.b, i, i2);
            wg8Var.m0 = dj4Var;
            if (!this.a) {
                dj4Var.f(wg8Var.K0, wg8Var.L0);
                dj4 dj4Var2 = wg8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                gn0 gn0Var = dj4Var2.J;
                if (gn0Var != null) {
                    Matrix matrix = gn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    gn0Var.c(matrix);
                    dj4Var2.b(false, false, false);
                }
            }
            wg8Var.m0.c(wg8Var);
            dj4 dj4Var3 = wg8Var.m0;
            dj4Var3.getClass();
            dj4Var3.postRunnable(new aj4(dj4Var3, i, i2, (byte) 1));
            wg8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wg8 wg8Var = this.c;
        dj4 dj4Var = wg8Var.m0;
        if (dj4Var != null) {
            dj4Var.postRunnable(new bj4(dj4Var, (byte) 0));
            wg8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        wg8 wg8Var = this.c;
        dj4 dj4Var = wg8Var.m0;
        if (dj4Var != null) {
            dj4Var.postRunnable(new aj4(dj4Var, i, i2, (byte) 1));
            wg8Var.m0.b(false, true, false);
            wg8Var.m0.postRunnable(new o28(this, (byte) 19));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
