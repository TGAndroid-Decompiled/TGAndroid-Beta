package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class hn6 implements Runnable {
    public final byte a;
    public final jn6 b;

    public hn6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override
    public final void run() {
        lv8 lv8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                lv8 lv8Var2 = jn6Var.a;
                if (lv8Var2 != null) {
                    lv8Var2.e();
                    return;
                }
                return;
            default:
                lwb lwbVar = jn6Var.c;
                if (lwbVar != null && jn6Var.R() && (lv8Var = jn6Var.a) != null && lv8Var.c == 0 && (launchActivity = LaunchActivity.O1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lwbVar.S();
                    return;
                }
                return;
        }
    }
}
