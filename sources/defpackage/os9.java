package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class os9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final qs9 a;

    public os9(qs9 qs9Var) {
        this.a = qs9Var;
    }

    @Override
    public final void onCameraInit() {
        qs9 qs9Var = this.a;
        ps9 ps9Var = qs9Var.a;
        if (qs9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ps9Var.getCameraSessionObject(), qs9Var.b, false, new os9(qs9Var), new ns9(qs9Var, (byte) 1), ps9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        qs9 qs9Var = this.a;
        qs9Var.d = currentTimeMillis;
        pm.r(qs9Var.h);
        if (!qs9Var.y) {
            if (j > 1000) {
                qs9Var.a.destroy(true, null);
                eq0 eq0Var = qs9Var.n;
                if (eq0Var != null) {
                    eq0Var.a(qs9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            qs9Var.a(false);
        }
    }
}
