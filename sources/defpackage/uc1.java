package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class uc1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public uc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                CameraView.CameraGLThread.c((CameraView.CameraGLThread) obj, surfaceTexture);
                return;
            case 1:
                ((gn4) obj).b(false, true, true);
                return;
            case 2:
                a6a a6aVar = (a6a) obj;
                synchronized (a6aVar.b) {
                    a6aVar.m = true;
                    a6aVar.b.notifyAll();
                }
                return;
            default:
                ((SurfaceTextureHelper) obj).lambda$new$0(surfaceTexture);
                return;
        }
    }
}
