package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class nt9 implements TextureView.SurfaceTextureListener {
    public final wt9 a;

    public nt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        wt9 wt9Var = this.a;
        wt9Var.r0 = surface;
        wt9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wt9 wt9Var = this.a;
        Surface surface = wt9Var.r0;
        wt9Var.r0 = null;
        bc6 bc6Var = new bc6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (wt9Var.s0 && sharedInstance != null) {
            wt9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, bc6Var);
        } else {
            wt9Var.s0 = false;
            bc6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wt9 wt9Var = this.a;
        if (!wt9Var.u0) {
            wt9Var.u0 = true;
            hm.r(wt9Var.M0);
            wt9Var.w.setVisibility(8);
            wt9Var.x.setVisibility(8);
            wt9Var.p();
            wt9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
