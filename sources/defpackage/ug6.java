package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class ug6 implements Runnable {
    public final byte a;
    public final wg6 b;

    public ug6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final void run() {
        xm8 xm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                xm8 xm8Var2 = wg6Var.a;
                if (xm8Var2 != null) {
                    xm8Var2.e();
                    return;
                }
                return;
            default:
                qkb qkbVar = wg6Var.c;
                if (qkbVar != null && wg6Var.H() && (xm8Var = wg6Var.a) != null && xm8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qkbVar.S();
                    return;
                }
                return;
        }
    }
}
