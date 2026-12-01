package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class db1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public db1(Object obj, byte b) {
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
                ((rh4) obj).b(false, true, true);
                return;
            case 2:
                gu9 gu9Var = (gu9) obj;
                synchronized (gu9Var.b) {
                    gu9Var.m = true;
                    gu9Var.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
