package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class uz9 implements TextureView.SurfaceTextureListener {
    public final d0a a;

    public uz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        d0a d0aVar = this.a;
        d0aVar.r0 = surface;
        d0aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        d0a d0aVar = this.a;
        Surface surface = d0aVar.r0;
        d0aVar.r0 = null;
        vg6 vg6Var = new vg6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d0aVar.s0 && sharedInstance != null) {
            d0aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, vg6Var);
        } else {
            d0aVar.s0 = false;
            vg6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        d0a d0aVar = this.a;
        if (!d0aVar.u0) {
            d0aVar.u0 = true;
            bm.r(d0aVar.M0);
            d0aVar.w.setVisibility(8);
            d0aVar.x.setVisibility(8);
            d0aVar.p();
            d0aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
