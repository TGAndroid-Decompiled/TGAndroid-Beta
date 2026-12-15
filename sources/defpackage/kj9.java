package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class kj9 implements TextureView.SurfaceTextureListener {
    public final cn0 a;
    public final oj9 b;

    public kj9(oj9 oj9Var, cn0 cn0Var) {
        this.b = oj9Var;
        this.a = cn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            oj9 oj9Var = this.b;
            if (oj9Var.d == null) {
                mj9 mj9Var = new mj9(oj9Var, surfaceTexture, this.a);
                oj9Var.d = mj9Var;
                mj9Var.n = i;
                mj9Var.r = i2;
                oj9Var.i();
                oj9Var.post(new jj9(this, (byte) 1));
                b68 b68Var = oj9Var.c;
                if (b68Var.v) {
                    b68Var.f.f(new z58(b68Var, b68Var.w, (byte) 0));
                    b68Var.w = null;
                    b68Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        oj9 oj9Var = this.b;
        if (oj9Var.d != null && !oj9Var.E) {
            b68 b68Var = oj9Var.c;
            b68Var.f.f(new g28(b68Var, new jj9(this, (byte) 2), (byte) 3));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        oj9 oj9Var = this.b;
        mj9 mj9Var = oj9Var.d;
        if (mj9Var == null) {
            return;
        }
        mj9Var.n = i;
        mj9Var.r = i2;
        oj9Var.i();
        mj9 mj9Var2 = oj9Var.d;
        mj9Var2.postRunnable(mj9Var2.x);
        oj9Var.d.postRunnable(new jj9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
