package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class nx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final px9 a;

    public nx9(px9 px9Var) {
        this.a = px9Var;
    }

    @Override
    public final void onCameraInit() {
        px9 px9Var = this.a;
        ox9 ox9Var = px9Var.a;
        if (px9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ox9Var.getCameraSessionObject(), px9Var.b, false, new nx9(px9Var), new mx9(px9Var, (byte) 1), ox9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        px9 px9Var = this.a;
        px9Var.d = currentTimeMillis;
        bm.r(px9Var.h);
        if (!px9Var.y) {
            if (j > 1000) {
                px9Var.a.destroy(true, null);
                zp0 zp0Var = px9Var.n;
                if (zp0Var != null) {
                    zp0Var.a(px9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            px9Var.a(false);
        }
    }
}
