package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class p8a implements TextureView.SurfaceTextureListener {
    public final y8a a;

    public p8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        y8a y8aVar = this.a;
        y8aVar.u0 = surface;
        y8aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        y8a y8aVar = this.a;
        Surface surface = y8aVar.u0;
        y8aVar.u0 = null;
        dn6 dn6Var = new dn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (y8aVar.v0 && sharedInstance != null) {
            y8aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, dn6Var);
        } else {
            y8aVar.v0 = false;
            dn6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        y8a y8aVar = this.a;
        if (!y8aVar.x0) {
            y8aVar.x0 = true;
            an.r(y8aVar.P0);
            y8aVar.w.setVisibility(8);
            y8aVar.x.setVisibility(8);
            y8aVar.p();
            y8aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
