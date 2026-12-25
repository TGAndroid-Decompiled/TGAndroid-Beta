package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class en6 implements Runnable {
    public final byte a;
    public final gn6 b;

    public en6(gn6 gn6Var, byte b) {
        this.a = b;
        this.b = gn6Var;
    }

    @Override
    public final void run() {
        lu8 lu8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        gn6 gn6Var = this.b;
        switch (b) {
            case 0:
                lu8 lu8Var2 = gn6Var.a;
                if (lu8Var2 != null) {
                    lu8Var2.e();
                    return;
                }
                return;
            default:
                nvb nvbVar = gn6Var.c;
                if (nvbVar != null && gn6Var.R() && (lu8Var = gn6Var.a) != null && lu8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nvbVar.S();
                    return;
                }
                return;
        }
    }
}
