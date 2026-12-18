package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class be1 extends x4a {
    public final de1 J;

    public be1(de1 de1Var, Context context) {
        super(context);
        this.J = de1Var;
    }

    @Override
    public final void c() {
        cm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        de1 de1Var = this.J;
        if (de1Var.R1) {
            de1Var.z(true, false);
        }
    }
}
