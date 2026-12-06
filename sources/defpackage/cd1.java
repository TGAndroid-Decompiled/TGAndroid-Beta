package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class cd1 extends qv9 {
    public final ed1 G;

    public cd1(ed1 ed1Var, Context context) {
        super(context);
        this.G = ed1Var;
    }

    @Override
    public final void c() {
        ul.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        ed1 ed1Var = this.G;
        if (ed1Var.O1) {
            ed1Var.z(true, false);
        }
    }
}
