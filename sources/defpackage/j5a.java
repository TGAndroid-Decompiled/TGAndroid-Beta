package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class j5a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final l5a a;

    public j5a(l5a l5aVar) {
        this.a = l5aVar;
    }

    @Override
    public final void onCameraInit() {
        l5a l5aVar = this.a;
        k5a k5aVar = l5aVar.a;
        if (l5aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(k5aVar.getCameraSessionObject(), l5aVar.b, false, new j5a(l5aVar), new i5a(l5aVar, (byte) 1), k5aVar, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        l5a l5aVar = this.a;
        l5aVar.d = currentTimeMillis;
        cn.r(l5aVar.h);
        if (!l5aVar.y) {
            if (j > 1000) {
                l5aVar.a.destroy(true, null);
                or0 or0Var = l5aVar.n;
                if (or0Var != null) {
                    or0Var.a(l5aVar.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            l5aVar.a(false);
        }
    }
}
