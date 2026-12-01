package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class id8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final em0 b;
    public final md8 c;

    public id8(md8 md8Var, boolean z, em0 em0Var) {
        this.c = md8Var;
        this.a = z;
        this.b = em0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        md8 md8Var = this.c;
        TextureView textureView = md8Var.j0;
        if (md8Var.m0 == null && surfaceTexture != null) {
            qh4 qh4Var = new qh4(surfaceTexture, md8Var.D0, md8Var.I0, md8Var.x0, this.a, this.b, i, i2);
            md8Var.m0 = qh4Var;
            if (!this.a) {
                qh4Var.f(md8Var.K0, md8Var.L0);
                qh4 qh4Var2 = md8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                jm0 jm0Var = qh4Var2.J;
                if (jm0Var != null) {
                    Matrix matrix = jm0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    jm0Var.c(matrix);
                    qh4Var2.b(false, false, false);
                }
            }
            md8Var.m0.c(md8Var);
            qh4 qh4Var3 = md8Var.m0;
            qh4Var3.getClass();
            qh4Var3.postRunnable(new mh4(qh4Var3, i, i2, (byte) 1));
            md8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        md8 md8Var = this.c;
        qh4 qh4Var = md8Var.m0;
        if (qh4Var != null) {
            qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
            md8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        md8 md8Var = this.c;
        qh4 qh4Var = md8Var.m0;
        if (qh4Var != null) {
            qh4Var.postRunnable(new mh4(qh4Var, i, i2, (byte) 1));
            md8Var.m0.b(false, true, false);
            md8Var.m0.postRunnable(new f58(this, (byte) 11));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
