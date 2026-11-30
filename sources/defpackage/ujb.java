package defpackage;

import org.webrtc.SurfaceTextureHelper;
public final class ujb implements Runnable {
    public final byte a;
    public final SurfaceTextureHelper b;

    public ujb(SurfaceTextureHelper surfaceTextureHelper, byte b) {
        this.a = b;
        this.b = surfaceTextureHelper;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SurfaceTextureHelper surfaceTextureHelper = this.b;
        switch (b) {
            case 0:
                SurfaceTextureHelper.c(surfaceTextureHelper);
                return;
            case 1:
                SurfaceTextureHelper.b(surfaceTextureHelper);
                return;
            case 2:
                SurfaceTextureHelper.a(surfaceTextureHelper);
                return;
            default:
                SurfaceTextureHelper.g(surfaceTextureHelper);
                return;
        }
    }
}
