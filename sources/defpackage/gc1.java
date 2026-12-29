package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class gc1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public gc1(Object obj, byte b) {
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
                ((mk4) obj).b(false, true, true);
                return;
            case 2:
                rz9 rz9Var = (rz9) obj;
                synchronized (rz9Var.c) {
                    rz9Var.n = true;
                    rz9Var.c.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
