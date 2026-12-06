package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class lh9 implements TextureView.SurfaceTextureListener {
    public final wm0 a;
    public final ph9 b;

    public lh9(ph9 ph9Var, wm0 wm0Var) {
        this.b = ph9Var;
        this.a = wm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ph9 ph9Var = this.b;
            if (ph9Var.d == null) {
                nh9 nh9Var = new nh9(ph9Var, surfaceTexture, this.a);
                ph9Var.d = nh9Var;
                nh9Var.n = i;
                nh9Var.r = i2;
                ph9Var.i();
                ph9Var.post(new kh9(this, (byte) 1));
                a48 a48Var = ph9Var.c;
                if (a48Var.v) {
                    a48Var.f.f(new y38(a48Var, a48Var.w, (byte) 0));
                    a48Var.w = null;
                    a48Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ph9 ph9Var = this.b;
        if (ph9Var.d != null && !ph9Var.E) {
            a48 a48Var = ph9Var.c;
            a48Var.f.f(new sj7(a48Var, new kh9(this, (byte) 2), (byte) 29));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ph9 ph9Var = this.b;
        nh9 nh9Var = ph9Var.d;
        if (nh9Var == null) {
            return;
        }
        nh9Var.n = i;
        nh9Var.r = i2;
        ph9Var.i();
        nh9 nh9Var2 = ph9Var.d;
        nh9Var2.postRunnable(nh9Var2.x);
        ph9Var.d.postRunnable(new kh9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
