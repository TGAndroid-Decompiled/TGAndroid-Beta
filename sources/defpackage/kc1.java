package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class kc1 extends gt9 {
    public final mc1 G;

    public kc1(mc1 mc1Var, Context context) {
        super(context);
        this.G = mc1Var;
    }

    @Override
    public final void c() {
        gl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        mc1 mc1Var = this.G;
        if (mc1Var.O1) {
            mc1Var.z(true, false);
        }
    }
}
