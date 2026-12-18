package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class jq9 implements TextureView.SurfaceTextureListener {
    public final tn0 a;
    public final nq9 b;

    public jq9(nq9 nq9Var, tn0 tn0Var) {
        this.b = nq9Var;
        this.a = tn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            nq9 nq9Var = this.b;
            if (nq9Var.d == null) {
                lq9 lq9Var = new lq9(nq9Var, surfaceTexture, this.a);
                nq9Var.d = lq9Var;
                lq9Var.n = i;
                lq9Var.r = i2;
                nq9Var.i();
                nq9Var.post(new iq9(this, (byte) 1));
                sc8 sc8Var = nq9Var.c;
                if (sc8Var.v) {
                    sc8Var.f.f(new qc8(sc8Var, sc8Var.w, (byte) 0));
                    sc8Var.w = null;
                    sc8Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        nq9 nq9Var = this.b;
        if (nq9Var.d != null && !nq9Var.H) {
            sc8 sc8Var = nq9Var.c;
            sc8Var.f.f(new j18(sc8Var, new iq9(this, (byte) 2), (byte) 15));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        nq9 nq9Var = this.b;
        lq9 lq9Var = nq9Var.d;
        if (lq9Var == null) {
            return;
        }
        lq9Var.n = i;
        lq9Var.r = i2;
        nq9Var.i();
        lq9 lq9Var2 = nq9Var.d;
        lq9Var2.postRunnable(lq9Var2.x);
        nq9Var.d.postRunnable(new iq9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
