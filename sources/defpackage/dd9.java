package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class dd9 implements TextureView.SurfaceTextureListener {
    public final tm0 a;
    public final hd9 b;

    public dd9(hd9 hd9Var, tm0 tm0Var) {
        this.b = hd9Var;
        this.a = tm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            hd9 hd9Var = this.b;
            if (hd9Var.d == null) {
                fd9 fd9Var = new fd9(hd9Var, surfaceTexture, this.a);
                hd9Var.d = fd9Var;
                fd9Var.n = i;
                fd9Var.r = i2;
                hd9Var.i();
                hd9Var.post(new cd9(this, (byte) 1));
                wz7 wz7Var = hd9Var.c;
                if (wz7Var.v) {
                    wz7Var.f.f(new uz7(wz7Var, wz7Var.w, (byte) 0));
                    wz7Var.w = null;
                    wz7Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        hd9 hd9Var = this.b;
        if (hd9Var.d != null && !hd9Var.E) {
            wz7 wz7Var = hd9Var.c;
            wz7Var.f.f(new vn7(wz7Var, new cd9(this, (byte) 2), (byte) 16));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        hd9 hd9Var = this.b;
        fd9 fd9Var = hd9Var.d;
        if (fd9Var == null) {
            return;
        }
        fd9Var.n = i;
        fd9Var.r = i2;
        hd9Var.i();
        fd9 fd9Var2 = hd9Var.d;
        fd9Var2.postRunnable(fd9Var2.x);
        hd9Var.d.postRunnable(new cd9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
