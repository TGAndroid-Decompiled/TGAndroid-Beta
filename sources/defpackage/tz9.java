package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class tz9 implements TextureView.SurfaceTextureListener {
    public final c0a a;

    public tz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        c0a c0aVar = this.a;
        c0aVar.r0 = surface;
        c0aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c0a c0aVar = this.a;
        Surface surface = c0aVar.r0;
        c0aVar.r0 = null;
        ug6 ug6Var = new ug6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c0aVar.s0 && sharedInstance != null) {
            c0aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, ug6Var);
        } else {
            c0aVar.s0 = false;
            ug6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        c0a c0aVar = this.a;
        if (!c0aVar.u0) {
            c0aVar.u0 = true;
            bm.r(c0aVar.M0);
            c0aVar.w.setVisibility(8);
            c0aVar.x.setVisibility(8);
            c0aVar.p();
            c0aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
