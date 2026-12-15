package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class hj9 implements TextureView.SurfaceTextureListener {
    public final cn0 a;
    public final lj9 b;

    public hj9(lj9 lj9Var, cn0 cn0Var) {
        this.b = lj9Var;
        this.a = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            lj9 lj9Var = this.b;
            if (lj9Var.d == null) {
                jj9 jj9Var = new jj9(lj9Var, surfaceTexture, this.a);
                lj9Var.d = jj9Var;
                jj9Var.n = i;
                jj9Var.r = i2;
                lj9Var.i();
                lj9Var.post(new gj9(this, (byte) 1));
                y58 y58Var = lj9Var.c;
                if (y58Var.v) {
                    y58Var.f.f(new w58(y58Var, y58Var.w, (byte) 0));
                    y58Var.w = null;
                    y58Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        lj9 lj9Var = this.b;
        if (lj9Var.d != null && !lj9Var.E) {
            y58 y58Var = lj9Var.c;
            y58Var.f.f(new p48(y58Var, new gj9(this, (byte) 2), (byte) 2));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        lj9 lj9Var = this.b;
        jj9 jj9Var = lj9Var.d;
        if (jj9Var == null) {
            return;
        }
        jj9Var.n = i;
        jj9Var.r = i2;
        lj9Var.i();
        jj9 jj9Var2 = lj9Var.d;
        jj9Var2.postRunnable(jj9Var2.x);
        lj9Var.d.postRunnable(new gj9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
