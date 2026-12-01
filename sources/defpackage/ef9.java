package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ef9 implements TextureView.SurfaceTextureListener {
    public final em0 a;
    public final if9 b;

    public ef9(if9 if9Var, em0 em0Var) {
        this.b = if9Var;
        this.a = em0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            if9 if9Var = this.b;
            if (if9Var.d == null) {
                gf9 gf9Var = new gf9(if9Var, surfaceTexture, this.a);
                if9Var.d = gf9Var;
                gf9Var.n = i;
                gf9Var.r = i2;
                if9Var.i();
                if9Var.post(new df9(this, (byte) 1));
                v18 v18Var = if9Var.c;
                if (v18Var.v) {
                    v18Var.f.f(new t18(v18Var, v18Var.w, (byte) 0));
                    v18Var.w = null;
                    v18Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if9 if9Var = this.b;
        if (if9Var.d != null && !if9Var.E) {
            v18 v18Var = if9Var.c;
            v18Var.f.f(new cp7(v18Var, new df9(this, (byte) 2), (byte) 19));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        if9 if9Var = this.b;
        gf9 gf9Var = if9Var.d;
        if (gf9Var == null) {
            return;
        }
        gf9Var.n = i;
        gf9Var.r = i2;
        if9Var.i();
        gf9 gf9Var2 = if9Var.d;
        gf9Var2.postRunnable(gf9Var2.x);
        if9Var.d.postRunnable(new df9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
