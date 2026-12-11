package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class ly9 implements TextureView.SurfaceTextureListener {
    public final uy9 a;

    public ly9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        uy9 uy9Var = this.a;
        uy9Var.r0 = surface;
        uy9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        uy9 uy9Var = this.a;
        Surface surface = uy9Var.r0;
        uy9Var.r0 = null;
        wf6 wf6Var = new wf6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (uy9Var.s0 && sharedInstance != null) {
            uy9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, wf6Var);
        } else {
            uy9Var.s0 = false;
            wf6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        uy9 uy9Var = this.a;
        if (!uy9Var.u0) {
            uy9Var.u0 = true;
            am.r(uy9Var.M0);
            uy9Var.w.setVisibility(8);
            uy9Var.x.setVisibility(8);
            uy9Var.p();
            uy9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
