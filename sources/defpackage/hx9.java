package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class hx9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final jx9 a;

    public hx9(jx9 jx9Var) {
        this.a = jx9Var;
    }

    @Override
    public final void onCameraInit() {
        jx9 jx9Var = this.a;
        ix9 ix9Var = jx9Var.a;
        if (jx9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(ix9Var.getCameraSessionObject(), jx9Var.b, false, new hx9(jx9Var), new gx9(jx9Var, (byte) 1), ix9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        jx9 jx9Var = this.a;
        jx9Var.d = currentTimeMillis;
        bm.r(jx9Var.h);
        if (!jx9Var.y) {
            if (j > 1000) {
                jx9Var.a.destroy(true, null);
                zp0 zp0Var = jx9Var.n;
                if (zp0Var != null) {
                    zp0Var.a(jx9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            jx9Var.a(false);
        }
    }
}
