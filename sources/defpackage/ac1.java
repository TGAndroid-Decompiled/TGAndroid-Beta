package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class ac1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public ac1(Object obj, byte b) {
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
                ((oj4) obj).b(false, true, true);
                return;
            case 2:
                i0a i0aVar = (i0a) obj;
                synchronized (i0aVar.b) {
                    i0aVar.m = true;
                    i0aVar.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
