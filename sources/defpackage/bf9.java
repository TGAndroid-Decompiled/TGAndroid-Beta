package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class bf9 implements TextureView.SurfaceTextureListener {
    public final em0 a;
    public final ff9 b;

    public bf9(ff9 ff9Var, em0 em0Var) {
        this.b = ff9Var;
        this.a = em0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ff9 ff9Var = this.b;
            if (ff9Var.d == null) {
                df9 df9Var = new df9(ff9Var, surfaceTexture, this.a);
                ff9Var.d = df9Var;
                df9Var.n = i;
                df9Var.r = i2;
                ff9Var.i();
                ff9Var.post(new af9(this, (byte) 1));
                s18 s18Var = ff9Var.c;
                if (s18Var.v) {
                    s18Var.f.f(new q18(s18Var, s18Var.w, (byte) 0));
                    s18Var.w = null;
                    s18Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ff9 ff9Var = this.b;
        if (ff9Var.d != null && !ff9Var.E) {
            s18 s18Var = ff9Var.c;
            s18Var.f.f(new bp7(s18Var, new af9(this, (byte) 2), (byte) 19));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ff9 ff9Var = this.b;
        df9 df9Var = ff9Var.d;
        if (df9Var == null) {
            return;
        }
        df9Var.n = i;
        df9Var.r = i2;
        ff9Var.i();
        df9 df9Var2 = ff9Var.d;
        df9Var2.postRunnable(df9Var2.x);
        ff9Var.d.postRunnable(new af9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
