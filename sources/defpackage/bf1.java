package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class bf1 extends m6a {
    public final df1 J;

    public bf1(df1 df1Var, Context context) {
        super(context);
        this.J = df1Var;
    }

    @Override
    public final void c() {
        cn.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        df1 df1Var = this.J;
        if (df1Var.R1) {
            df1Var.z(true, false);
        }
    }
}
