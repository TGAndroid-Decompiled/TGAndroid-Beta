package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class cb6 implements Runnable {
    public final byte a;
    public final eb6 b;

    public cb6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override
    public final void run() {
        og8 og8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                og8 og8Var2 = eb6Var.a;
                if (og8Var2 != null) {
                    og8Var2.e();
                    return;
                }
                return;
            default:
                cfb cfbVar = eb6Var.c;
                if (cfbVar != null && eb6Var.Q() && (og8Var = eb6Var.a) != null && og8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    cfbVar.S();
                    return;
                }
                return;
        }
    }
}
