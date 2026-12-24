package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class hd1 extends kz9 {
    public final jd1 G;

    public hd1(jd1 jd1Var, Context context) {
        super(context);
        this.G = jd1Var;
    }

    @Override
    public final void c() {
        bm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        jd1 jd1Var = this.G;
        if (jd1Var.O1) {
            jd1Var.z(true, false);
        }
    }
}
