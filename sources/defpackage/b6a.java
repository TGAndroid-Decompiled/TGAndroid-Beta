package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class b6a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final d6a a;

    public b6a(d6a d6aVar) {
        this.a = d6aVar;
    }

    @Override
    public final void onCameraInit() {
        d6a d6aVar = this.a;
        c6a c6aVar = d6aVar.a;
        if (d6aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(c6aVar.getCameraSessionObject(), d6aVar.b, false, new b6a(d6aVar), new a6a(d6aVar, (byte) 1), c6aVar, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        d6a d6aVar = this.a;
        d6aVar.d = currentTimeMillis;
        an.r(d6aVar.h);
        if (!d6aVar.y) {
            if (j > 1000) {
                d6aVar.a.destroy(true, null);
                kr0 kr0Var = d6aVar.n;
                if (kr0Var != null) {
                    kr0Var.a(d6aVar.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            d6aVar.a(false);
        }
    }
}
