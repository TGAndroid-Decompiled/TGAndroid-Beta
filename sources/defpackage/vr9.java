package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class vr9 implements TextureView.SurfaceTextureListener {
    public final po0 a;
    public final zr9 b;

    public vr9(zr9 zr9Var, po0 po0Var) {
        this.b = zr9Var;
        this.a = po0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            zr9 zr9Var = this.b;
            if (zr9Var.d == null) {
                xr9 xr9Var = new xr9(zr9Var, surfaceTexture, this.a);
                zr9Var.d = xr9Var;
                xr9Var.n = i;
                xr9Var.r = i2;
                zr9Var.i();
                zr9Var.post(new ur9(this, (byte) 1));
                ce8 ce8Var = zr9Var.c;
                if (ce8Var.v) {
                    ce8Var.f.f(new ae8(ce8Var, ce8Var.w, (byte) 0));
                    ce8Var.w = null;
                    ce8Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zr9 zr9Var = this.b;
        if (zr9Var.d != null && !zr9Var.H) {
            ce8 ce8Var = zr9Var.c;
            ce8Var.f.f(new y18(ce8Var, new ur9(this, (byte) 2), (byte) 18));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zr9 zr9Var = this.b;
        xr9 xr9Var = zr9Var.d;
        if (xr9Var == null) {
            return;
        }
        xr9Var.n = i;
        xr9Var.r = i2;
        zr9Var.i();
        xr9 xr9Var2 = zr9Var.d;
        xr9Var2.postRunnable(xr9Var2.x);
        zr9Var.d.postRunnable(new ur9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
