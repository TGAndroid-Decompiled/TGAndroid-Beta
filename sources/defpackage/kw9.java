package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class kw9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final mw9 a;

    public kw9(mw9 mw9Var) {
        this.a = mw9Var;
    }

    @Override
    public final void onCameraInit() {
        mw9 mw9Var = this.a;
        lw9 lw9Var = mw9Var.a;
        if (mw9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(lw9Var.getCameraSessionObject(), mw9Var.b, false, new kw9(mw9Var), new jw9(mw9Var, (byte) 1), lw9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        mw9 mw9Var = this.a;
        mw9Var.d = currentTimeMillis;
        bm.r(mw9Var.h);
        if (!mw9Var.y) {
            if (j > 1000) {
                mw9Var.a.destroy(true, null);
                yp0 yp0Var = mw9Var.n;
                if (yp0Var != null) {
                    yp0Var.a(mw9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            mw9Var.a(false);
        }
    }
}
