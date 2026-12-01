package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class et9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final gt9 a;

    public et9(gt9 gt9Var) {
        this.a = gt9Var;
    }

    @Override
    public final void onCameraInit() {
        gt9 gt9Var = this.a;
        ft9 ft9Var = gt9Var.a;
        if (gt9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ft9Var.getCameraSessionObject(), gt9Var.b, false, new et9(gt9Var), new dt9(gt9Var, (byte) 1), ft9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        gt9 gt9Var = this.a;
        gt9Var.d = currentTimeMillis;
        gl.r(gt9Var.h);
        if (!gt9Var.y) {
            if (j > 1000) {
                gt9Var.a.destroy(true, null);
                bp0 bp0Var = gt9Var.n;
                if (bp0Var != null) {
                    bp0Var.a(gt9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            gt9Var.a(false);
        }
    }
}
