package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class lx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final nx9 a;

    public lx9(nx9 nx9Var) {
        this.a = nx9Var;
    }

    @Override
    public final void onCameraInit() {
        nx9 nx9Var = this.a;
        mx9 mx9Var = nx9Var.a;
        if (nx9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(mx9Var.getCameraSessionObject(), nx9Var.b, false, new lx9(nx9Var), new kx9(nx9Var, (byte) 1), mx9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        nx9 nx9Var = this.a;
        nx9Var.d = currentTimeMillis;
        bm.r(nx9Var.h);
        if (!nx9Var.y) {
            if (j > 1000) {
                nx9Var.a.destroy(true, null);
                zp0 zp0Var = nx9Var.n;
                if (zp0Var != null) {
                    zp0Var.a(nx9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            nx9Var.a(false);
        }
    }
}
