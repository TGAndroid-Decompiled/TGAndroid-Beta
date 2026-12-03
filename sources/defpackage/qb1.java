package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.camera.CameraView;
import org.webrtc.SurfaceTextureHelper;
public final class qb1 implements SurfaceTexture.OnFrameAvailableListener {
    public final byte a;
    public final Object b;

    public qb1(Object obj, byte b) {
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
                ((mi4) obj).b(false, true, true);
                return;
            case 2:
                xu9 xu9Var = (xu9) obj;
                synchronized (xu9Var.b) {
                    xu9Var.m = true;
                    xu9Var.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
