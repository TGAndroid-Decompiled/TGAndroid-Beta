package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class hc6 implements Runnable {
    public final byte a;
    public final jc6 b;

    public hc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override
    public final void run() {
        wh8 wh8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 0:
                wh8 wh8Var2 = jc6Var.a;
                if (wh8Var2 != null) {
                    wh8Var2.e();
                    return;
                }
                return;
            default:
                jgb jgbVar = jc6Var.c;
                if (jgbVar != null && jc6Var.P() && (wh8Var = jc6Var.a) != null && wh8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    jgbVar.S();
                    return;
                }
                return;
        }
    }
}
