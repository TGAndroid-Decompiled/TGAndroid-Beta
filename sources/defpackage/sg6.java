package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class sg6 implements Runnable {
    public final byte a;
    public final ug6 b;

    public sg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void run() {
        hn8 hn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                hn8 hn8Var2 = ug6Var.a;
                if (hn8Var2 != null) {
                    hn8Var2.e();
                    return;
                }
                return;
            default:
                qmb qmbVar = ug6Var.c;
                if (qmbVar != null && ug6Var.J0() && (hn8Var = ug6Var.a) != null && hn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qmbVar.S();
                    return;
                }
                return;
        }
    }
}
