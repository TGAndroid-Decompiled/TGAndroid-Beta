package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class hb8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tm0 b;
    public final kb8 c;

    public hb8(kb8 kb8Var, boolean z, tm0 tm0Var) {
        this.c = kb8Var;
        this.a = z;
        this.b = tm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        kb8 kb8Var = this.c;
        TextureView textureView = kb8Var.j0;
        if (kb8Var.m0 == null && surfaceTexture != null) {
            vg4 vg4Var = new vg4(surfaceTexture, kb8Var.D0, kb8Var.I0, kb8Var.x0, this.a, this.b, i, i2);
            kb8Var.m0 = vg4Var;
            if (!this.a) {
                vg4Var.f(kb8Var.K0, kb8Var.L0);
                vg4 vg4Var2 = kb8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                ym0 ym0Var = vg4Var2.J;
                if (ym0Var != null) {
                    Matrix matrix = ym0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    ym0Var.c(matrix);
                    vg4Var2.b(false, false, false);
                }
            }
            kb8Var.m0.c(kb8Var);
            vg4 vg4Var3 = kb8Var.m0;
            vg4Var3.getClass();
            vg4Var3.postRunnable(new sg4(vg4Var3, i, i2, (byte) 1));
            kb8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kb8 kb8Var = this.c;
        vg4 vg4Var = kb8Var.m0;
        if (vg4Var != null) {
            vg4Var.postRunnable(new tg4(vg4Var, (byte) 0));
            kb8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        kb8 kb8Var = this.c;
        vg4 vg4Var = kb8Var.m0;
        if (vg4Var != null) {
            vg4Var.postRunnable(new sg4(vg4Var, i, i2, (byte) 1));
            kb8Var.m0.b(false, true, false);
            kb8Var.m0.postRunnable(new z48(this, (byte) 8));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
