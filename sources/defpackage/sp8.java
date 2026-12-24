package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class sp8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final to0 b;
    public final wp8 c;

    public sp8(wp8 wp8Var, boolean z, to0 to0Var) {
        this.c = wp8Var;
        this.a = z;
        this.b = to0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        wp8 wp8Var = this.c;
        TextureView textureView = wp8Var.m0;
        if (wp8Var.p0 == null && surfaceTexture != null) {
            ko4 ko4Var = new ko4(surfaceTexture, wp8Var.G0, wp8Var.L0, wp8Var.A0, this.a, this.b, i, i2);
            wp8Var.p0 = ko4Var;
            if (!this.a) {
                ko4Var.f(wp8Var.N0, wp8Var.O0);
                ko4 ko4Var2 = wp8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yo0 yo0Var = ko4Var2.M;
                if (yo0Var != null) {
                    Matrix matrix = yo0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yo0Var.c(matrix);
                    ko4Var2.b(false, false, false);
                }
            }
            wp8Var.p0.c(wp8Var);
            ko4 ko4Var3 = wp8Var.p0;
            ko4Var3.getClass();
            ko4Var3.postRunnable(new ho4(ko4Var3, i, i2, (byte) 1));
            wp8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wp8 wp8Var = this.c;
        ko4 ko4Var = wp8Var.p0;
        if (ko4Var != null) {
            ko4Var.postRunnable(new io4(ko4Var, (byte) 0));
            wp8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        wp8 wp8Var = this.c;
        ko4 ko4Var = wp8Var.p0;
        if (ko4Var != null) {
            ko4Var.postRunnable(new ho4(ko4Var, i, i2, (byte) 1));
            wp8Var.p0.b(false, true, false);
            wp8Var.p0.postRunnable(new x28(this, (byte) 27));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
