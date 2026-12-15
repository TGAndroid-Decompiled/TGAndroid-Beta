package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class kd1 extends nx9 {
    public final md1 G;

    public kd1(md1 md1Var, Context context) {
        super(context);
        this.G = md1Var;
    }

    @Override
    public final void c() {
        bm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        md1 md1Var = this.G;
        if (md1Var.O1) {
            md1Var.z(true, false);
        }
    }
}
