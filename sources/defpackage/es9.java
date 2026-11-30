package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class es9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final hs9 a;

    public es9(hs9 hs9Var) {
        this.a = hs9Var;
    }

    @Override
    public final void onCameraInit() {
        hs9 hs9Var = this.a;
        fs9 fs9Var = hs9Var.a;
        if (hs9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(fs9Var.getCameraSessionObject(), hs9Var.b, false, new es9(hs9Var), new ds9(hs9Var, (byte) 1), fs9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        hs9 hs9Var = this.a;
        hs9Var.d = currentTimeMillis;
        hl.r(hs9Var.h);
        if (!hs9Var.y) {
            if (j > 1000) {
                hs9Var.a.destroy(true, null);
                qo0 qo0Var = hs9Var.n;
                if (qo0Var != null) {
                    qo0Var.a(hs9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            hs9Var.a(false);
        }
    }
}
