package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class rg6 implements Runnable {
    public final byte a;
    public final tg6 b;

    public rg6(tg6 tg6Var, byte b) {
        this.a = b;
        this.b = tg6Var;
    }

    @Override
    public final void run() {
        gn8 gn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        tg6 tg6Var = this.b;
        switch (b) {
            case 0:
                gn8 gn8Var2 = tg6Var.a;
                if (gn8Var2 != null) {
                    gn8Var2.e();
                    return;
                }
                return;
            default:
                nmb nmbVar = tg6Var.c;
                if (nmbVar != null && tg6Var.J0() && (gn8Var = tg6Var.a) != null && gn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nmbVar.S();
                    return;
                }
                return;
        }
    }
}
