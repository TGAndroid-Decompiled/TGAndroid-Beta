package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class kd6 implements Runnable {
    public final byte a;
    public final md6 b;

    public kd6(md6 md6Var, byte b) {
        this.a = b;
        this.b = md6Var;
    }

    @Override
    public final void run() {
        vj8 vj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        md6 md6Var = this.b;
        switch (b) {
            case 0:
                vj8 vj8Var2 = md6Var.a;
                if (vj8Var2 != null) {
                    vj8Var2.e();
                    return;
                }
                return;
            default:
                efb efbVar = md6Var.c;
                if (efbVar != null && md6Var.P() && (vj8Var = md6Var.a) != null && vj8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    efbVar.S();
                    return;
                }
                return;
        }
    }
}
