package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class il9 implements TextureView.SurfaceTextureListener {
    public final an0 a;
    public final ml9 b;

    public il9(ml9 ml9Var, an0 an0Var) {
        this.b = ml9Var;
        this.a = an0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ml9 ml9Var = this.b;
            if (ml9Var.d == null) {
                kl9 kl9Var = new kl9(ml9Var, surfaceTexture, this.a);
                ml9Var.d = kl9Var;
                kl9Var.n = i;
                kl9Var.r = i2;
                ml9Var.i();
                ml9Var.post(new hl9(this, (byte) 1));
                v78 v78Var = ml9Var.c;
                if (v78Var.v) {
                    v78Var.f.f(new t78(v78Var, v78Var.w, (byte) 0));
                    v78Var.w = null;
                    v78Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ml9 ml9Var = this.b;
        if (ml9Var.d != null && !ml9Var.E) {
            v78 v78Var = ml9Var.c;
            v78Var.f.f(new b08(v78Var, new hl9(this, (byte) 2), (byte) 8));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ml9 ml9Var = this.b;
        kl9 kl9Var = ml9Var.d;
        if (kl9Var == null) {
            return;
        }
        kl9Var.n = i;
        kl9Var.r = i2;
        ml9Var.i();
        kl9 kl9Var2 = ml9Var.d;
        kl9Var2.postRunnable(kl9Var2.x);
        ml9Var.d.postRunnable(new hl9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
