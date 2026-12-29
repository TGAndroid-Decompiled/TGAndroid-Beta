package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ik9 implements TextureView.SurfaceTextureListener {
    public final tn0 a;
    public final mk9 b;

    public ik9(mk9 mk9Var, tn0 tn0Var) {
        this.b = mk9Var;
        this.a = tn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            mk9 mk9Var = this.b;
            if (mk9Var.d == null) {
                kk9 kk9Var = new kk9(mk9Var, surfaceTexture, this.a);
                mk9Var.d = kk9Var;
                kk9Var.n = i;
                kk9Var.r = i2;
                mk9Var.i();
                mk9Var.post(new hk9(this, (byte) 1));
                a88 a88Var = mk9Var.c;
                if (a88Var.v) {
                    a88Var.f.f(new y78(a88Var, a88Var.w, (byte) 0));
                    a88Var.w = null;
                    a88Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mk9 mk9Var = this.b;
        if (mk9Var.d != null && !mk9Var.H) {
            a88 a88Var = mk9Var.c;
            a88Var.f.f(new lv7(a88Var, new hk9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        mk9 mk9Var = this.b;
        kk9 kk9Var = mk9Var.d;
        if (kk9Var == null) {
            return;
        }
        kk9Var.n = i;
        kk9Var.r = i2;
        mk9Var.i();
        kk9 kk9Var2 = mk9Var.d;
        kk9Var2.postRunnable(kk9Var2.x);
        mk9Var.d.postRunnable(new hk9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
