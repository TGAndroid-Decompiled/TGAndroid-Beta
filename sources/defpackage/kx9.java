package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class kx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final mx9 a;

    public kx9(mx9 mx9Var) {
        this.a = mx9Var;
    }

    @Override
    public final void onCameraInit() {
        mx9 mx9Var = this.a;
        lx9 lx9Var = mx9Var.a;
        if (mx9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(lx9Var.getCameraSessionObject(), mx9Var.b, false, new kx9(mx9Var), new jx9(mx9Var, (byte) 1), lx9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        mx9 mx9Var = this.a;
        mx9Var.d = currentTimeMillis;
        bm.r(mx9Var.h);
        if (!mx9Var.y) {
            if (j > 1000) {
                mx9Var.a.destroy(true, null);
                zp0 zp0Var = mx9Var.n;
                if (zp0Var != null) {
                    zp0Var.a(mx9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            mx9Var.a(false);
        }
    }
}
