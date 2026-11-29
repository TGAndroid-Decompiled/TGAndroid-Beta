package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class rb1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public rb1(Object obj, byte b) {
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
                ((vg4) obj).b(false, true, true);
                return;
            case 2:
                fs9 fs9Var = (fs9) obj;
                synchronized (fs9Var.b) {
                    fs9Var.m = true;
                    fs9Var.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
