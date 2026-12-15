package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class lj9 implements TextureView.SurfaceTextureListener {
    public final cn0 a;
    public final pj9 b;

    public lj9(pj9 pj9Var, cn0 cn0Var) {
        this.b = pj9Var;
        this.a = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            pj9 pj9Var = this.b;
            if (pj9Var.d == null) {
                nj9 nj9Var = new nj9(pj9Var, surfaceTexture, this.a);
                pj9Var.d = nj9Var;
                nj9Var.n = i;
                nj9Var.r = i2;
                pj9Var.i();
                pj9Var.post(new kj9(this, (byte) 1));
                c68 c68Var = pj9Var.c;
                if (c68Var.v) {
                    c68Var.f.f(new a68(c68Var, c68Var.w, (byte) 0));
                    c68Var.w = null;
                    c68Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        pj9 pj9Var = this.b;
        if (pj9Var.d != null && !pj9Var.E) {
            c68 c68Var = pj9Var.c;
            c68Var.f.f(new h28(c68Var, new kj9(this, (byte) 2), (byte) 3));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        pj9 pj9Var = this.b;
        nj9 nj9Var = pj9Var.d;
        if (nj9Var == null) {
            return;
        }
        nj9Var.n = i;
        nj9Var.r = i2;
        pj9Var.i();
        nj9 nj9Var2 = pj9Var.d;
        nj9Var2.postRunnable(nj9Var2.x);
        pj9Var.d.postRunnable(new kj9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
