package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class gf8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final rm0 b;
    public final kf8 c;

    public gf8(kf8 kf8Var, boolean z, rm0 rm0Var) {
        this.c = kf8Var;
        this.a = z;
        this.b = rm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        kf8 kf8Var = this.c;
        TextureView textureView = kf8Var.j0;
        if (kf8Var.m0 == null && surfaceTexture != null) {
            vi4 vi4Var = new vi4(surfaceTexture, kf8Var.D0, kf8Var.I0, kf8Var.x0, this.a, this.b, i, i2);
            kf8Var.m0 = vi4Var;
            if (!this.a) {
                vi4Var.f(kf8Var.K0, kf8Var.L0);
                vi4 vi4Var2 = kf8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                wm0 wm0Var = vi4Var2.J;
                if (wm0Var != null) {
                    Matrix matrix = wm0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    wm0Var.c(matrix);
                    vi4Var2.b(false, false, false);
                }
            }
            kf8Var.m0.c(kf8Var);
            vi4 vi4Var3 = kf8Var.m0;
            vi4Var3.getClass();
            vi4Var3.postRunnable(new si4(vi4Var3, i, i2, (byte) 1));
            kf8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kf8 kf8Var = this.c;
        vi4 vi4Var = kf8Var.m0;
        if (vi4Var != null) {
            vi4Var.postRunnable(new ti4(vi4Var, (byte) 0));
            kf8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        kf8 kf8Var = this.c;
        vi4 vi4Var = kf8Var.m0;
        if (vi4Var != null) {
            vi4Var.postRunnable(new si4(vi4Var, i, i2, (byte) 1));
            kf8Var.m0.b(false, true, false);
            kf8Var.m0.postRunnable(new s58(this, (byte) 14));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
