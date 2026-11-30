package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class ft9 implements TextureView.SurfaceTextureListener {
    public final ot9 a;

    public ft9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        ot9 ot9Var = this.a;
        ot9Var.r0 = surface;
        ot9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ot9 ot9Var = this.a;
        Surface surface = ot9Var.r0;
        ot9Var.r0 = null;
        fb6 fb6Var = new fb6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (ot9Var.s0 && sharedInstance != null) {
            ot9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, fb6Var);
        } else {
            ot9Var.s0 = false;
            fb6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ot9 ot9Var = this.a;
        if (!ot9Var.u0) {
            ot9Var.u0 = true;
            gl.r(ot9Var.M0);
            ot9Var.w.setVisibility(8);
            ot9Var.x.setVisibility(8);
            ot9Var.p();
            ot9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
