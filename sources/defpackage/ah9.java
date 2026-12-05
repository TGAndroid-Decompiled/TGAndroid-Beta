package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class ah9 implements TextureView.SurfaceTextureListener {
    public final rm0 a;
    public final eh9 b;

    public ah9(eh9 eh9Var, rm0 rm0Var) {
        this.b = eh9Var;
        this.a = rm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture != null) {
            eh9 eh9Var = this.b;
            if (eh9Var.d == null) {
                ch9 ch9Var = new ch9(eh9Var, surfaceTexture, this.a);
                eh9Var.d = ch9Var;
                ch9Var.n = i;
                ch9Var.r = i2;
                eh9Var.i();
                eh9Var.post(new zg9(this, (byte) 1));
                u38 u38Var = eh9Var.c;
                if (u38Var.v) {
                    u38Var.f.f(new r38(u38Var, u38Var.w, (byte) 0));
                    u38Var.w = null;
                    u38Var.v = false;
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        eh9 eh9Var = this.b;
        if (eh9Var.d != null && !eh9Var.E) {
            u38 u38Var = eh9Var.c;
            u38Var.f.f(new s38(u38Var, new zg9(this, (byte) 2), (byte) 0));
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        eh9 eh9Var = this.b;
        ch9 ch9Var = eh9Var.d;
        if (ch9Var == null) {
            return;
        }
        ch9Var.n = i;
        ch9Var.r = i2;
        eh9Var.i();
        ch9 ch9Var2 = eh9Var.d;
        ch9Var2.postRunnable(ch9Var2.x);
        eh9Var.d.postRunnable(new zg9(this, (byte) 0));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
