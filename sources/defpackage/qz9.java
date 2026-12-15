package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class qz9 implements TextureView.SurfaceTextureListener {
    public final zz9 a;

    public qz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        zz9 zz9Var = this.a;
        zz9Var.r0 = surface;
        zz9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zz9 zz9Var = this.a;
        Surface surface = zz9Var.r0;
        zz9Var.r0 = null;
        sg6 sg6Var = new sg6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (zz9Var.s0 && sharedInstance != null) {
            zz9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, sg6Var);
        } else {
            zz9Var.s0 = false;
            sg6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        zz9 zz9Var = this.a;
        if (!zz9Var.u0) {
            zz9Var.u0 = true;
            bm.r(zz9Var.M0);
            zz9Var.w.setVisibility(8);
            zz9Var.x.setVisibility(8);
            zz9Var.p();
            zz9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
