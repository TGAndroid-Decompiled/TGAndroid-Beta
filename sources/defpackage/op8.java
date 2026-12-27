package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class op8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final po0 b;
    public final sp8 c;

    public op8(sp8 sp8Var, boolean z, po0 po0Var) {
        this.c = sp8Var;
        this.a = z;
        this.b = po0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        sp8 sp8Var = this.c;
        TextureView textureView = sp8Var.m0;
        if (sp8Var.p0 == null && surfaceTexture != null) {
            do4 do4Var = new do4(surfaceTexture, sp8Var.G0, sp8Var.L0, sp8Var.A0, this.a, this.b, i, i2);
            sp8Var.p0 = do4Var;
            if (!this.a) {
                do4Var.f(sp8Var.N0, sp8Var.O0);
                do4 do4Var2 = sp8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                uo0 uo0Var = do4Var2.M;
                if (uo0Var != null) {
                    Matrix matrix = uo0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    uo0Var.c(matrix);
                    do4Var2.b(false, false, false);
                }
            }
            sp8Var.p0.c(sp8Var);
            do4 do4Var3 = sp8Var.p0;
            do4Var3.getClass();
            do4Var3.postRunnable(new ao4(do4Var3, i, i2, (byte) 1));
            sp8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        sp8 sp8Var = this.c;
        do4 do4Var = sp8Var.p0;
        if (do4Var != null) {
            do4Var.postRunnable(new bo4(do4Var, (byte) 0));
            sp8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        sp8 sp8Var = this.c;
        do4 do4Var = sp8Var.p0;
        if (do4Var != null) {
            do4Var.postRunnable(new ao4(do4Var, i, i2, (byte) 1));
            sp8Var.p0.b(false, true, false);
            sp8Var.p0.postRunnable(new s28(this, (byte) 27));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
