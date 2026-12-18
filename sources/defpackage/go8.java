package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class go8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tn0 b;
    public final ko8 c;

    public go8(ko8 ko8Var, boolean z, tn0 tn0Var) {
        this.c = ko8Var;
        this.a = z;
        this.b = tn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ko8 ko8Var = this.c;
        TextureView textureView = ko8Var.m0;
        if (ko8Var.p0 == null && surfaceTexture != null) {
            gn4 gn4Var = new gn4(surfaceTexture, ko8Var.G0, ko8Var.L0, ko8Var.A0, this.a, this.b, i, i2);
            ko8Var.p0 = gn4Var;
            if (!this.a) {
                gn4Var.f(ko8Var.N0, ko8Var.O0);
                gn4 gn4Var2 = ko8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yn0 yn0Var = gn4Var2.M;
                if (yn0Var != null) {
                    Matrix matrix = yn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yn0Var.c(matrix);
                    gn4Var2.b(false, false, false);
                }
            }
            ko8Var.p0.c(ko8Var);
            gn4 gn4Var3 = ko8Var.p0;
            gn4Var3.getClass();
            gn4Var3.postRunnable(new cn4(gn4Var3, i, i2, (byte) 1));
            ko8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ko8 ko8Var = this.c;
        gn4 gn4Var = ko8Var.p0;
        if (gn4Var != null) {
            gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
            ko8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ko8 ko8Var = this.c;
        gn4 gn4Var = ko8Var.p0;
        if (gn4Var != null) {
            gn4Var.postRunnable(new cn4(gn4Var, i, i2, (byte) 1));
            ko8Var.p0.b(false, true, false);
            ko8Var.p0.postRunnable(new p88(this, (byte) 21));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
