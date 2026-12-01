package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class ed6 implements Runnable {
    public final byte a;
    public final gd6 b;

    public ed6(gd6 gd6Var, byte b) {
        this.a = b;
        this.b = gd6Var;
    }

    @Override
    public final void run() {
        yi8 yi8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        gd6 gd6Var = this.b;
        switch (b) {
            case 0:
                yi8 yi8Var2 = gd6Var.a;
                if (yi8Var2 != null) {
                    yi8Var2.e();
                    return;
                }
                return;
            default:
                khb khbVar = gd6Var.c;
                if (khbVar != null && gd6Var.M() && (yi8Var = gd6Var.a) != null && yi8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    khbVar.S();
                    return;
                }
                return;
        }
    }
}
