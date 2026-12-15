package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class dc1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public dc1(Object obj, byte b) {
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
                ((pj4) obj).b(false, true, true);
                return;
            case 2:
                iy9 iy9Var = (iy9) obj;
                synchronized (iy9Var.b) {
                    iy9Var.m = true;
                    iy9Var.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
