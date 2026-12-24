package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class bs9 implements TextureView.SurfaceTextureListener {
    public final to0 a;
    public final fs9 b;

    public bs9(fs9 fs9Var, to0 to0Var) {
        this.b = fs9Var;
        this.a = to0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            fs9 fs9Var = this.b;
            if (fs9Var.d == null) {
                ds9 ds9Var = new ds9(fs9Var, surfaceTexture, this.a);
                fs9Var.d = ds9Var;
                ds9Var.n = i;
                ds9Var.r = i2;
                fs9Var.i();
                fs9Var.post(new as9(this, (byte) 1));
                he8 he8Var = fs9Var.c;
                if (he8Var.v) {
                    he8Var.f.f(new fe8(he8Var, he8Var.w, (byte) 0));
                    he8Var.w = null;
                    he8Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        fs9 fs9Var = this.b;
        if (fs9Var.d != null && !fs9Var.H) {
            he8 he8Var = fs9Var.c;
            he8Var.f.f(new d28(he8Var, new as9(this, (byte) 2), (byte) 18));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        fs9 fs9Var = this.b;
        ds9 ds9Var = fs9Var.d;
        if (ds9Var == null) {
            return;
        }
        ds9Var.n = i;
        ds9Var.r = i2;
        fs9Var.i();
        ds9 ds9Var2 = fs9Var.d;
        ds9Var2.postRunnable(ds9Var2.x);
        fs9Var.d.postRunnable(new as9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
