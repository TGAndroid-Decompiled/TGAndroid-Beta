package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class tw9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final vw9 a;

    public tw9(vw9 vw9Var) {
        this.a = vw9Var;
    }

    @Override
    public final void onCameraInit() {
        vw9 vw9Var = this.a;
        uw9 uw9Var = vw9Var.a;
        if (vw9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(uw9Var.getCameraSessionObject(), vw9Var.b, false, new tw9(vw9Var), new sw9(vw9Var, (byte) 1), uw9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        vw9 vw9Var = this.a;
        vw9Var.d = currentTimeMillis;
        nm.r(vw9Var.h);
        if (!vw9Var.y) {
            if (j > 1000) {
                vw9Var.a.destroy(true, null);
                mq0 mq0Var = vw9Var.n;
                if (mq0Var != null) {
                    mq0Var.a(vw9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            vw9Var.a(false);
        }
    }
}
