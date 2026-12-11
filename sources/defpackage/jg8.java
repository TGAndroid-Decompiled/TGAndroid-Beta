package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class jg8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final cn0 b;
    public final ng8 c;

    public jg8(ng8 ng8Var, boolean z, cn0 cn0Var) {
        this.c = ng8Var;
        this.a = z;
        this.b = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ng8 ng8Var = this.c;
        TextureView textureView = ng8Var.j0;
        if (ng8Var.m0 == null && surfaceTexture != null) {
            cj4 cj4Var = new cj4(surfaceTexture, ng8Var.D0, ng8Var.I0, ng8Var.x0, this.a, this.b, i, i2);
            ng8Var.m0 = cj4Var;
            if (!this.a) {
                cj4Var.f(ng8Var.K0, ng8Var.L0);
                cj4 cj4Var2 = ng8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                hn0 hn0Var = cj4Var2.J;
                if (hn0Var != null) {
                    Matrix matrix = hn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    hn0Var.c(matrix);
                    cj4Var2.b(false, false, false);
                }
            }
            ng8Var.m0.c(ng8Var);
            cj4 cj4Var3 = ng8Var.m0;
            cj4Var3.getClass();
            cj4Var3.postRunnable(new zi4(cj4Var3, i, i2, (byte) 1));
            ng8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ng8 ng8Var = this.c;
        cj4 cj4Var = ng8Var.m0;
        if (cj4Var != null) {
            cj4Var.postRunnable(new aj4(cj4Var, (byte) 0));
            ng8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ng8 ng8Var = this.c;
        cj4 cj4Var = ng8Var.m0;
        if (cj4Var != null) {
            cj4Var.postRunnable(new zi4(cj4Var, i, i2, (byte) 1));
            ng8Var.m0.b(false, true, false);
            ng8Var.m0.postRunnable(new w48(this, (byte) 17));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
