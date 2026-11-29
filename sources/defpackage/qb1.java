package defpackage;

import org.telegram.messenger.camera.CameraView;
public final class qb1 implements Runnable {
    public final byte a;
    public final CameraView.CameraGLThread b;

    public qb1(CameraView.CameraGLThread cameraGLThread, byte b) {
        this.a = b;
        this.b = cameraGLThread;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CameraView.CameraGLThread cameraGLThread = this.b;
        switch (b) {
            case 0:
                CameraView.CameraGLThread.g(cameraGLThread);
                return;
            case 1:
                CameraView.CameraGLThread.e(cameraGLThread);
                return;
            case 2:
                CameraView.CameraGLThread.f(cameraGLThread);
                return;
            case 3:
                CameraView.CameraGLThread.d(cameraGLThread);
                return;
            case 4:
                CameraView.CameraGLThread.a(cameraGLThread);
                return;
            default:
                CameraView.CameraGLThread.b(cameraGLThread);
                return;
        }
    }
}
