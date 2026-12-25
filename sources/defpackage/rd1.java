package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class rd1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public rd1(Object obj, byte b) {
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
                ((io4) obj).b(false, true, true);
                return;
            case 2:
                o6a o6aVar = (o6a) obj;
                synchronized (o6aVar.c) {
                    o6aVar.n = true;
                    o6aVar.c.notifyAll();
                }
                return;
            default:
                ((SurfaceTextureHelper) obj).lambda$new$0(surfaceTexture);
                return;
        }
    }
}
