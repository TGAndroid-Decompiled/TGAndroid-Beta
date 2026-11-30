package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class tc9 implements TextureView.SurfaceTextureListener {
    public final tl0 a;
    public final xc9 b;

    public tc9(xc9 xc9Var, tl0 tl0Var) {
        this.b = xc9Var;
        this.a = tl0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            xc9 xc9Var = this.b;
            if (xc9Var.d == null) {
                vc9 vc9Var = new vc9(xc9Var, surfaceTexture, this.a);
                xc9Var.d = vc9Var;
                vc9Var.n = i;
                vc9Var.r = i2;
                xc9Var.i();
                xc9Var.post(new sc9(this, (byte) 1));
                kz7 kz7Var = xc9Var.c;
                if (kz7Var.v) {
                    kz7Var.f.f(new iz7(kz7Var, kz7Var.w, (byte) 0));
                    kz7Var.w = null;
                    kz7Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        xc9 xc9Var = this.b;
        if (xc9Var.d != null && !xc9Var.E) {
            kz7 kz7Var = xc9Var.c;
            kz7Var.f.f(new an7(kz7Var, new sc9(this, (byte) 2), (byte) 19));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        xc9 xc9Var = this.b;
        vc9 vc9Var = xc9Var.d;
        if (vc9Var == null) {
            return;
        }
        vc9Var.n = i;
        vc9Var.r = i2;
        xc9Var.i();
        vc9 vc9Var2 = xc9Var.d;
        vc9Var2.postRunnable(vc9Var2.x);
        xc9Var.d.postRunnable(new sc9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
