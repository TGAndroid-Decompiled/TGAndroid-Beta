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
                ((qh4) obj).b(false, true, true);
                return;
            case 2:
                hu9 hu9Var = (hu9) obj;
                synchronized (hu9Var.b) {
                    hu9Var.m = true;
                    hu9Var.b.notifyAll();
                }
                return;
            default:
                ((SurfaceTextureHelper) obj).lambda$new$0(surfaceTexture);
                return;
        }
    }
}
