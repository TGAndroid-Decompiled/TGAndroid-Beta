package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class oi9 implements TextureView.SurfaceTextureListener {
    public final bn0 a;
    public final si9 b;

    public oi9(si9 si9Var, bn0 bn0Var) {
        this.b = si9Var;
        this.a = bn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            si9 si9Var = this.b;
            if (si9Var.d == null) {
                qi9 qi9Var = new qi9(si9Var, surfaceTexture, this.a);
                si9Var.d = qi9Var;
                qi9Var.n = i;
                qi9Var.r = i2;
                si9Var.i();
                si9Var.post(new ni9(this, (byte) 1));
                i58 i58Var = si9Var.c;
                if (i58Var.v) {
                    i58Var.f.f(new g58(i58Var, i58Var.w, (byte) 0));
                    i58Var.w = null;
                    i58Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        si9 si9Var = this.b;
        if (si9Var.d != null && !si9Var.E) {
            i58 i58Var = si9Var.c;
            i58Var.f.f(new y38(i58Var, new ni9(this, (byte) 2), (byte) 2));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        si9 si9Var = this.b;
        qi9 qi9Var = si9Var.d;
        if (qi9Var == null) {
            return;
        }
        qi9Var.n = i;
        qi9Var.r = i2;
        si9Var.i();
        qi9 qi9Var2 = si9Var.d;
        qi9Var2.postRunnable(qi9Var2.x);
        si9Var.d.postRunnable(new ni9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
