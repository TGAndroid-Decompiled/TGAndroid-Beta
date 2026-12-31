package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ce8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final nn0 b;
    public final ge8 c;

    public ce8(ge8 ge8Var, boolean z, nn0 nn0Var) {
        this.c = ge8Var;
        this.a = z;
        this.b = nn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ge8 ge8Var = this.c;
        TextureView textureView = ge8Var.m0;
        if (ge8Var.p0 == null && surfaceTexture != null) {
            ci4 ci4Var = new ci4(surfaceTexture, ge8Var.G0, ge8Var.L0, ge8Var.A0, this.a, this.b, i, i2);
            ge8Var.p0 = ci4Var;
            if (!this.a) {
                ci4Var.f(ge8Var.N0, ge8Var.O0);
                ci4 ci4Var2 = ge8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                sn0 sn0Var = ci4Var2.M;
                if (sn0Var != null) {
                    Matrix matrix = sn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    sn0Var.c(matrix);
                    ci4Var2.b(false, false, false);
                }
            }
            ge8Var.p0.c(ge8Var);
            ci4 ci4Var3 = ge8Var.p0;
            ci4Var3.getClass();
            ci4Var3.postRunnable(new zh4(ci4Var3, i, i2, (byte) 1));
            ge8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ge8 ge8Var = this.c;
        ci4 ci4Var = ge8Var.p0;
        if (ci4Var != null) {
            ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
            ge8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ge8 ge8Var = this.c;
        ci4 ci4Var = ge8Var.p0;
        if (ci4Var != null) {
            ci4Var.postRunnable(new zh4(ci4Var, i, i2, (byte) 1));
            ge8Var.p0.b(false, true, false);
            ge8Var.p0.postRunnable(new sr7(this, (byte) 28));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
