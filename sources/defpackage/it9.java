package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class it9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final kt9 a;

    public it9(kt9 kt9Var) {
        this.a = kt9Var;
    }

    @Override
    public final void onCameraInit() {
        kt9 kt9Var = this.a;
        jt9 jt9Var = kt9Var.a;
        if (kt9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(jt9Var.getCameraSessionObject(), kt9Var.b, false, new it9(kt9Var), new ht9(kt9Var, (byte) 1), jt9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        kt9 kt9Var = this.a;
        kt9Var.d = currentTimeMillis;
        gl.r(kt9Var.h);
        if (!kt9Var.y) {
            if (j > 1000) {
                kt9Var.a.destroy(true, null);
                bp0 bp0Var = kt9Var.n;
                if (bp0Var != null) {
                    bp0Var.a(kt9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            kt9Var.a(false);
        }
    }
}
