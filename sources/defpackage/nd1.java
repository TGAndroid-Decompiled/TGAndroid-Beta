package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class nd1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public nd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CameraView.CameraGLThread) obj).updTex(surfaceTexture);
                return;
            case 1:
                ((do4) obj).b(false, true, true);
                return;
            case 2:
                h7a h7aVar = (h7a) obj;
                synchronized (h7aVar.c) {
                    h7aVar.n = true;
                    h7aVar.c.notifyAll();
                }
                return;
            default:
                ((SurfaceTextureHelper) obj).lambda$new$0(surfaceTexture);
                return;
        }
    }
}
