package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class ae6 implements Runnable {
    public final byte a;
    public final ce6 b;

    public ae6(ce6 ce6Var, byte b) {
        this.a = b;
        this.b = ce6Var;
    }

    @Override
    public final void run() {
        sj8 sj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ce6 ce6Var = this.b;
        switch (b) {
            case 0:
                sj8 sj8Var2 = ce6Var.a;
                if (sj8Var2 != null) {
                    sj8Var2.e();
                    return;
                }
                return;
            default:
                hib hibVar = ce6Var.c;
                if (hibVar != null && ce6Var.N() && (sj8Var = ce6Var.a) != null && sj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    hibVar.S();
                    return;
                }
                return;
        }
    }
}
