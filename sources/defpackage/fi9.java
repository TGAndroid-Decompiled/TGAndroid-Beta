package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class fi9 implements TextureView.SurfaceTextureListener {
    public final cn0 a;
    public final ji9 b;

    public fi9(ji9 ji9Var, cn0 cn0Var) {
        this.b = ji9Var;
        this.a = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            ji9 ji9Var = this.b;
            if (ji9Var.d == null) {
                hi9 hi9Var = new hi9(ji9Var, surfaceTexture, this.a);
                ji9Var.d = hi9Var;
                hi9Var.n = i;
                hi9Var.r = i2;
                ji9Var.i();
                ji9Var.post(new ei9(this, (byte) 1));
                x48 x48Var = ji9Var.c;
                if (x48Var.v) {
                    x48Var.f.f(new u48(x48Var, x48Var.w, (byte) 0));
                    x48Var.w = null;
                    x48Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ji9 ji9Var = this.b;
        if (ji9Var.d != null && !ji9Var.E) {
            x48 x48Var = ji9Var.c;
            x48Var.f.f(new m38(x48Var, new ei9(this, (byte) 2), (byte) 2));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ji9 ji9Var = this.b;
        hi9 hi9Var = ji9Var.d;
        if (hi9Var == null) {
            return;
        }
        hi9Var.n = i;
        hi9Var.r = i2;
        ji9Var.i();
        hi9 hi9Var2 = ji9Var.d;
        hi9Var2.postRunnable(hi9Var2.x);
        ji9Var.d.postRunnable(new ei9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
