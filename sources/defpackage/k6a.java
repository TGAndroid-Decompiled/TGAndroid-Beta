package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class k6a implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final m6a a;

    public k6a(m6a m6aVar) {
        this.a = m6aVar;
    }

    @Override
    public final void onCameraInit() {
        m6a m6aVar = this.a;
        l6a l6aVar = m6aVar.a;
        if (m6aVar.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(l6aVar.getCameraSessionObject(), m6aVar.b, false, new k6a(m6aVar), new j6a(m6aVar, (byte) 1), l6aVar, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        m6a m6aVar = this.a;
        m6aVar.d = currentTimeMillis;
        cn.r(m6aVar.h);
        if (!m6aVar.y) {
            if (j > 1000) {
                m6aVar.a.destroy(true, null);
                pr0 pr0Var = m6aVar.n;
                if (pr0Var != null) {
                    pr0Var.a(m6aVar.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            m6aVar.a(false);
        }
    }
}
