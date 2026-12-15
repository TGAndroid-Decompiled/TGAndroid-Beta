package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class pg6 implements Runnable {
    public final byte a;
    public final rg6 b;

    public pg6(rg6 rg6Var, byte b) {
        this.a = b;
        this.b = rg6Var;
    }

    @Override
    public final void run() {
        dn8 dn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        rg6 rg6Var = this.b;
        switch (b) {
            case 0:
                dn8 dn8Var2 = rg6Var.a;
                if (dn8Var2 != null) {
                    dn8Var2.e();
                    return;
                }
                return;
            default:
                gmb gmbVar = rg6Var.c;
                if (gmbVar != null && rg6Var.J0() && (dn8Var = rg6Var.a) != null && dn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    gmbVar.S();
                    return;
                }
                return;
        }
    }
}
