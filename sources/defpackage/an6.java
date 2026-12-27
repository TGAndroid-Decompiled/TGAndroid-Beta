package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class an6 implements Runnable {
    public final byte a;
    public final cn6 b;

    public an6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override
    public final void run() {
        hv8 hv8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                hv8 hv8Var2 = cn6Var.a;
                if (hv8Var2 != null) {
                    hv8Var2.e();
                    return;
                }
                return;
            default:
                ewb ewbVar = cn6Var.c;
                if (ewbVar != null && cn6Var.L() && (hv8Var = cn6Var.a) != null && hv8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ewbVar.S();
                    return;
                }
                return;
        }
    }
}
