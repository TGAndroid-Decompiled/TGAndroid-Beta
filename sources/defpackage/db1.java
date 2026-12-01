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
                du9 du9Var = (du9) obj;
                synchronized (du9Var.b) {
                    du9Var.m = true;
                    du9Var.b.notifyAll();
                }
                return;
            default:
                SurfaceTextureHelper.d((SurfaceTextureHelper) obj, surfaceTexture);
                return;
        }
    }
}
