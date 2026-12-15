package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class nj9 implements TextureView.SurfaceTextureListener {
    public final cn0 a;
    public final rj9 b;

    public nj9(rj9 rj9Var, cn0 cn0Var) {
        this.b = rj9Var;
        this.a = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            rj9 rj9Var = this.b;
            if (rj9Var.d == null) {
                pj9 pj9Var = new pj9(rj9Var, surfaceTexture, this.a);
                rj9Var.d = pj9Var;
                pj9Var.n = i;
                pj9Var.r = i2;
                rj9Var.i();
                rj9Var.post(new mj9(this, (byte) 1));
                e68 e68Var = rj9Var.c;
                if (e68Var.v) {
                    e68Var.f.f(new c68(e68Var, e68Var.w, (byte) 0));
                    e68Var.w = null;
                    e68Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        rj9 rj9Var = this.b;
        if (rj9Var.d != null && !rj9Var.E) {
            e68 e68Var = rj9Var.c;
            e68Var.f.f(new k28(e68Var, new mj9(this, (byte) 2), (byte) 3));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        rj9 rj9Var = this.b;
        pj9 pj9Var = rj9Var.d;
        if (pj9Var == null) {
            return;
        }
        pj9Var.n = i;
        pj9Var.r = i2;
        rj9Var.i();
        pj9 pj9Var2 = rj9Var.d;
        pj9Var2.postRunnable(pj9Var2.x);
        rj9Var.d.postRunnable(new mj9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
