package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class tf6 implements Runnable {
    public final byte a;
    public final vf6 b;

    public tf6(vf6 vf6Var, byte b) {
        this.a = b;
        this.b = vf6Var;
    }

    @Override
    public final void run() {
        dm8 dm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        vf6 vf6Var = this.b;
        switch (b) {
            case 0:
                dm8 dm8Var2 = vf6Var.a;
                if (dm8Var2 != null) {
                    dm8Var2.e();
                    return;
                }
                return;
            default:
                ukb ukbVar = vf6Var.c;
                if (ukbVar != null && vf6Var.S() && (dm8Var = vf6Var.a) != null && dm8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ukbVar.S();
                    return;
                }
                return;
        }
    }
}
