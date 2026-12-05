package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class nx9 implements TextureView.SurfaceTextureListener {
    public final wx9 a;

    public nx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        wx9 wx9Var = this.a;
        wx9Var.r0 = surface;
        wx9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wx9 wx9Var = this.a;
        Surface surface = wx9Var.r0;
        wx9Var.r0 = null;
        ne6 ne6Var = new ne6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (wx9Var.s0 && sharedInstance != null) {
            wx9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ne6Var);
        } else {
            wx9Var.s0 = false;
            ne6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wx9 wx9Var = this.a;
        if (!wx9Var.u0) {
            wx9Var.u0 = true;
            pl.r(wx9Var.M0);
            wx9Var.w.setVisibility(8);
            wx9Var.x.setVisibility(8);
            wx9Var.p();
            wx9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
