package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class v4a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final x4a a;

    public v4a(x4a x4aVar) {
        this.a = x4aVar;
    }

    @Override
    public final void onCameraInit() {
        x4a x4aVar = this.a;
        w4a w4aVar = x4aVar.a;
        if (x4aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(w4aVar.getCameraSessionObject(), x4aVar.b, false, new v4a(x4aVar), new u4a(x4aVar, (byte) 1), w4aVar, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        x4a x4aVar = this.a;
        x4aVar.d = currentTimeMillis;
        cm.r(x4aVar.h);
        if (!x4aVar.y) {
            if (j > 1000) {
                x4aVar.a.destroy(true, null);
                pq0 pq0Var = x4aVar.n;
                if (pq0Var != null) {
                    pq0Var.a(x4aVar.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            x4aVar.a(false);
        }
    }
}
