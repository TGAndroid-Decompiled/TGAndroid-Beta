package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class vf9 implements TextureView.SurfaceTextureListener {
    public final rm0 a;
    public final zf9 b;

    public vf9(zf9 zf9Var, rm0 rm0Var) {
        this.b = zf9Var;
        this.a = rm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            zf9 zf9Var = this.b;
            if (zf9Var.d == null) {
                xf9 xf9Var = new xf9(zf9Var, surfaceTexture, this.a);
                zf9Var.d = xf9Var;
                xf9Var.n = i;
                xf9Var.r = i2;
                zf9Var.i();
                zf9Var.post(new uf9(this, (byte) 1));
                m28 m28Var = zf9Var.c;
                if (m28Var.v) {
                    m28Var.f.f(new k28(m28Var, m28Var.w, (byte) 0));
                    m28Var.w = null;
                    m28Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zf9 zf9Var = this.b;
        if (zf9Var.d != null && !zf9Var.E) {
            m28 m28Var = zf9Var.c;
            m28Var.f.f(new sp7(m28Var, new uf9(this, (byte) 2), (byte) 20));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zf9 zf9Var = this.b;
        xf9 xf9Var = zf9Var.d;
        if (xf9Var == null) {
            return;
        }
        xf9Var.n = i;
        xf9Var.r = i2;
        zf9Var.i();
        xf9 xf9Var2 = zf9Var.d;
        xf9Var2.postRunnable(xf9Var2.x);
        zf9Var.d.postRunnable(new uf9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
