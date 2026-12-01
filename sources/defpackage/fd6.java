package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class fd6 implements Runnable {
    public final byte a;
    public final hd6 b;

    public fd6(hd6 hd6Var, byte b) {
        this.a = b;
        this.b = hd6Var;
    }

    @Override
    public final void run() {
        aj8 aj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        hd6 hd6Var = this.b;
        switch (b) {
            case 0:
                aj8 aj8Var2 = hd6Var.a;
                if (aj8Var2 != null) {
                    aj8Var2.e();
                    return;
                }
                return;
            default:
                nhb nhbVar = hd6Var.c;
                if (nhbVar != null && hd6Var.M() && (aj8Var = hd6Var.a) != null && aj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nhbVar.S();
                    return;
                }
                return;
        }
    }
}
