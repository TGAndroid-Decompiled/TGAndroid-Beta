package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
public final class od6 implements pv9, TextureView.SurfaceTextureListener {
    public final wj8 a;
    public volatile Surface b;
    public boolean c;

    public od6(wj8 wj8Var) {
        this.a = wj8Var;
        wj8Var.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = wj8Var.getSurfaceTexture();
        if (surfaceTexture != null) {
            this.b = new Surface(surfaceTexture);
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void c(SurfaceTexture surfaceTexture) {
        if (this.c) {
            if (surfaceTexture != null) {
                ou9.I(this, new zv5(surfaceTexture, (byte) 12));
                return;
            }
            return;
        }
        this.c = true;
        Surface surface = this.b;
        this.b = null;
        ou9.I(this, new nd6(surface, surfaceTexture, (byte) 1));
    }

    @Override
    public final Surface getSurface() {
        return this.b;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.c) {
            return;
        }
        this.b = new Surface(surfaceTexture);
        ou9.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (this.c) {
            return false;
        }
        Surface surface = this.b;
        this.b = null;
        ou9.I(this, new nd6(surface, surfaceTexture, (byte) 0));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void a(int i, int i2) {
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
