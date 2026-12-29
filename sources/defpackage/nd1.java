package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class nd1 extends py9 {
    public final pd1 J;

    public nd1(pd1 pd1Var, Context context) {
        super(context);
        this.J = pd1Var;
    }

    @Override
    public final void c() {
        nm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        pd1 pd1Var = this.J;
        if (pd1Var.R1) {
            pd1Var.z(true, false);
        }
    }
}
