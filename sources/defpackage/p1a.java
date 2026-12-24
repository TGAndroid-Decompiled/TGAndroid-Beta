package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class p1a implements TextureView.SurfaceTextureListener {
    public final y1a a;

    public p1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        y1a y1aVar = this.a;
        y1aVar.r0 = surface;
        y1aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        y1a y1aVar = this.a;
        Surface surface = y1aVar.r0;
        y1aVar.r0 = null;
        jh6 jh6Var = new jh6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (y1aVar.s0 && sharedInstance != null) {
            y1aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, jh6Var);
        } else {
            y1aVar.s0 = false;
            jh6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        y1a y1aVar = this.a;
        if (!y1aVar.u0) {
            y1aVar.u0 = true;
            bm.r(y1aVar.M0);
            y1aVar.w.setVisibility(8);
            y1aVar.x.setVisibility(8);
            y1aVar.p();
            y1aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
