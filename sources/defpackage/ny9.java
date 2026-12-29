package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ny9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final py9 a;

    public ny9(py9 py9Var) {
        this.a = py9Var;
    }

    @Override
    public final void onCameraInit() {
        py9 py9Var = this.a;
        oy9 oy9Var = py9Var.a;
        if (py9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(oy9Var.getCameraSessionObject(), py9Var.b, false, new ny9(py9Var), new my9(py9Var, (byte) 1), oy9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        py9 py9Var = this.a;
        py9Var.d = currentTimeMillis;
        nm.r(py9Var.h);
        if (!py9Var.y) {
            if (j > 1000) {
                py9Var.a.destroy(true, null);
                mq0 mq0Var = py9Var.n;
                if (mq0Var != null) {
                    mq0Var.a(py9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            py9Var.a(false);
        }
    }
}
