package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class iz9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final kz9 a;

    public iz9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override
    public final void onCameraInit() {
        kz9 kz9Var = this.a;
        jz9 jz9Var = kz9Var.a;
        if (kz9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(jz9Var.getCameraSessionObject(), kz9Var.b, false, new iz9(kz9Var), new hz9(kz9Var, (byte) 1), jz9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        kz9 kz9Var = this.a;
        kz9Var.d = currentTimeMillis;
        bm.r(kz9Var.h);
        if (!kz9Var.y) {
            if (j > 1000) {
                kz9Var.a.destroy(true, null);
                xp0 xp0Var = kz9Var.n;
                if (xp0Var != null) {
                    xp0Var.a(kz9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            kz9Var.a(false);
        }
    }
}
