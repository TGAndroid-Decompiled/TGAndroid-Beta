package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class so8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final so0 b;
    public final xo8 c;

    public so8(xo8 xo8Var, boolean z, so0 so0Var) {
        this.c = xo8Var;
        this.a = z;
        this.b = so0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        xo8 xo8Var = this.c;
        TextureView textureView = xo8Var.m0;
        if (xo8Var.p0 == null && surfaceTexture != null) {
            io4 io4Var = new io4(surfaceTexture, xo8Var.G0, xo8Var.L0, xo8Var.A0, this.a, this.b, i, i2);
            xo8Var.p0 = io4Var;
            if (!this.a) {
                io4Var.f(xo8Var.N0, xo8Var.O0);
                io4 io4Var2 = xo8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                xo0 xo0Var = io4Var2.M;
                if (xo0Var != null) {
                    Matrix matrix = xo0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    xo0Var.c(matrix);
                    io4Var2.b(false, false, false);
                }
            }
            xo8Var.p0.c(xo8Var);
            io4 io4Var3 = xo8Var.p0;
            io4Var3.getClass();
            io4Var3.postRunnable(new fo4(io4Var3, i, i2, (byte) 1));
            xo8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        xo8 xo8Var = this.c;
        io4 io4Var = xo8Var.p0;
        if (io4Var != null) {
            io4Var.postRunnable(new go4(io4Var, (byte) 0));
            xo8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        xo8 xo8Var = this.c;
        io4 io4Var = xo8Var.p0;
        if (io4Var != null) {
            io4Var.postRunnable(new fo4(io4Var, i, i2, (byte) 1));
            xo8Var.p0.b(false, true, false);
            xo8Var.p0.postRunnable(new p18(this, (byte) 29));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
