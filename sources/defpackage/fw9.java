package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class fw9 implements TextureView.SurfaceTextureListener {
    public final ow9 a;

    public fw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        ow9 ow9Var = this.a;
        ow9Var.r0 = surface;
        ow9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ow9 ow9Var = this.a;
        Surface surface = ow9Var.r0;
        ow9Var.r0 = null;
        ce6 ce6Var = new ce6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (ow9Var.s0 && sharedInstance != null) {
            ow9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ce6Var);
        } else {
            ow9Var.s0 = false;
            ce6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ow9 ow9Var = this.a;
        if (!ow9Var.u0) {
            ow9Var.u0 = true;
            ol.r(ow9Var.M0);
            ow9Var.w.setVisibility(8);
            ow9Var.x.setVisibility(8);
            ow9Var.p();
            ow9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
