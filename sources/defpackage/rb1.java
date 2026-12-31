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
                ((ci4) obj).b(false, true, true);
                return;
            case 2:
                tt9 tt9Var = (tt9) obj;
                synchronized (tt9Var.c) {
                    tt9Var.n = true;
                    tt9Var.c.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
