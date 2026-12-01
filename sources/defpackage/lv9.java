package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class lv9 implements TextureView.SurfaceTextureListener {
    public final uv9 a;

    public lv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        uv9 uv9Var = this.a;
        uv9Var.r0 = surface;
        uv9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        uv9 uv9Var = this.a;
        Surface surface = uv9Var.r0;
        uv9Var.r0 = null;
        hd6 hd6Var = new hd6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (uv9Var.s0 && sharedInstance != null) {
            uv9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, hd6Var);
        } else {
            uv9Var.s0 = false;
            hd6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        uv9 uv9Var = this.a;
        if (!uv9Var.u0) {
            uv9Var.u0 = true;
            gl.r(uv9Var.M0);
            uv9Var.w.setVisibility(8);
            uv9Var.x.setVisibility(8);
            uv9Var.p();
            uv9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
