package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class ve1 extends d6a {
    public final xe1 J;

    public ve1(xe1 xe1Var, Context context) {
        super(context);
        this.J = xe1Var;
    }

    @Override
    public final void c() {
        an.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        xe1 xe1Var = this.J;
        if (xe1Var.R1) {
            xe1Var.z(true, false);
        }
    }
}
