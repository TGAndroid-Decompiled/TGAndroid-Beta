package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class md1 extends vw9 {
    public final od1 J;

    public md1(od1 od1Var, Context context) {
        super(context);
        this.J = od1Var;
    }

    @Override
    public final void c() {
        nm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        od1 od1Var = this.J;
        if (od1Var.R1) {
            od1Var.z(true, false);
        }
    }
}
