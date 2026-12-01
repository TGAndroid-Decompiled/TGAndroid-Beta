package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ff9 implements TextureView.SurfaceTextureListener {
    public final em0 a;
    public final jf9 b;

    public ff9(jf9 jf9Var, em0 em0Var) {
        this.b = jf9Var;
        this.a = em0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            jf9 jf9Var = this.b;
            if (jf9Var.d == null) {
                hf9 hf9Var = new hf9(jf9Var, surfaceTexture, this.a);
                jf9Var.d = hf9Var;
                hf9Var.n = i;
                hf9Var.r = i2;
                jf9Var.i();
                jf9Var.post(new ef9(this, (byte) 1));
                w18 w18Var = jf9Var.c;
                if (w18Var.v) {
                    w18Var.f.f(new u18(w18Var, w18Var.w, (byte) 0));
                    w18Var.w = null;
                    w18Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        jf9 jf9Var = this.b;
        if (jf9Var.d != null && !jf9Var.E) {
            w18 w18Var = jf9Var.c;
            w18Var.f.f(new cp7(w18Var, new ef9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        jf9 jf9Var = this.b;
        hf9 hf9Var = jf9Var.d;
        if (hf9Var == null) {
            return;
        }
        hf9Var.n = i;
        hf9Var.r = i2;
        jf9Var.i();
        hf9 hf9Var2 = jf9Var.d;
        hf9Var2.postRunnable(hf9Var2.x);
        jf9Var.d.postRunnable(new ef9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
