package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class aw9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final cw9 a;

    public aw9(cw9 cw9Var) {
        this.a = cw9Var;
    }

    @Override
    public final void onCameraInit() {
        cw9 cw9Var = this.a;
        bw9 bw9Var = cw9Var.a;
        if (cw9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(bw9Var.getCameraSessionObject(), cw9Var.b, false, new aw9(cw9Var), new zv9(cw9Var, (byte) 1), bw9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        cw9 cw9Var = this.a;
        cw9Var.d = currentTimeMillis;
        am.r(cw9Var.h);
        if (!cw9Var.y) {
            if (j > 1000) {
                cw9Var.a.destroy(true, null);
                zp0 zp0Var = cw9Var.n;
                if (zp0Var != null) {
                    zp0Var.a(cw9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            cw9Var.a(false);
        }
    }
}
