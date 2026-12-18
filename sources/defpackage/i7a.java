package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class i7a implements TextureView.SurfaceTextureListener {
    public final r7a a;

    public i7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        r7a r7aVar = this.a;
        r7aVar.u0 = surface;
        r7aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        r7a r7aVar = this.a;
        Surface surface = r7aVar.u0;
        r7aVar.u0 = null;
        bm6 bm6Var = new bm6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (r7aVar.v0 && sharedInstance != null) {
            r7aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, bm6Var);
        } else {
            r7aVar.v0 = false;
            bm6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        r7a r7aVar = this.a;
        if (!r7aVar.x0) {
            r7aVar.x0 = true;
            cm.r(r7aVar.P0);
            r7aVar.w.setVisibility(8);
            r7aVar.x.setVisibility(8);
            r7aVar.p();
            r7aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
