package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class gh6 implements Runnable {
    public final byte a;
    public final ih6 b;

    public gh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override
    public final void run() {
        zo8 zo8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                zo8 zo8Var2 = ih6Var.a;
                if (zo8Var2 != null) {
                    zo8Var2.e();
                    return;
                }
                return;
            default:
                qob qobVar = ih6Var.c;
                if (qobVar != null && ih6Var.P() && (zo8Var = ih6Var.a) != null && zo8Var.c == 0 && (launchActivity = LaunchActivity.L1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qobVar.S();
                    return;
                }
                return;
        }
    }
}
