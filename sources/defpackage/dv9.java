package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class dv9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final fv9 a;

    public dv9(fv9 fv9Var) {
        this.a = fv9Var;
    }

    @Override
    public final void onCameraInit() {
        fv9 fv9Var = this.a;
        ev9 ev9Var = fv9Var.a;
        if (fv9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ev9Var.getCameraSessionObject(), fv9Var.b, false, new dv9(fv9Var), new cv9(fv9Var, (byte) 1), ev9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        fv9 fv9Var = this.a;
        fv9Var.d = currentTimeMillis;
        pl.r(fv9Var.h);
        if (!fv9Var.y) {
            if (j > 1000) {
                fv9Var.a.destroy(true, null);
                op0 op0Var = fv9Var.n;
                if (op0Var != null) {
                    op0Var.a(fv9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            fv9Var.a(false);
        }
    }
}
