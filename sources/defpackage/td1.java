package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class td1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public td1(Object obj, byte b) {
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
                ((ko4) obj).b(false, true, true);
                return;
            case 2:
                o7a o7aVar = (o7a) obj;
                synchronized (o7aVar.c) {
                    o7aVar.n = true;
                    o7aVar.c.notifyAll();
                }
                return;
            default:
                ((SurfaceTextureHelper) obj).lambda$new$0(surfaceTexture);
                return;
        }
    }
}
