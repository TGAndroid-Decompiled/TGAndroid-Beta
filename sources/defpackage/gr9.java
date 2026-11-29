package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class gr9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final ir9 a;

    public gr9(ir9 ir9Var) {
        this.a = ir9Var;
    }

    @Override
    public final void onCameraInit() {
        ir9 ir9Var = this.a;
        hr9 hr9Var = ir9Var.a;
        if (ir9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(hr9Var.getCameraSessionObject(), ir9Var.b, false, new gr9(ir9Var), new fr9(ir9Var, (byte) 1), hr9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        ir9 ir9Var = this.a;
        ir9Var.d = currentTimeMillis;
        hm.r(ir9Var.h);
        if (!ir9Var.y) {
            if (j > 1000) {
                ir9Var.a.destroy(true, null);
                qp0 qp0Var = ir9Var.n;
                if (qp0Var != null) {
                    qp0Var.a(ir9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            ir9Var.a(false);
        }
    }
}
