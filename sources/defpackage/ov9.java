package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class ov9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final qv9 a;

    public ov9(qv9 qv9Var) {
        this.a = qv9Var;
    }

    @Override
    public final void onCameraInit() {
        qv9 qv9Var = this.a;
        pv9 pv9Var = qv9Var.a;
        if (qv9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(pv9Var.getCameraSessionObject(), qv9Var.b, false, new ov9(qv9Var), new nv9(qv9Var, (byte) 1), pv9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        qv9 qv9Var = this.a;
        qv9Var.d = currentTimeMillis;
        ul.r(qv9Var.h);
        if (!qv9Var.y) {
            if (j > 1000) {
                qv9Var.a.destroy(true, null);
                tp0 tp0Var = qv9Var.n;
                if (tp0Var != null) {
                    tp0Var.a(qv9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            qv9Var.a(false);
        }
    }
}
