package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class uf6 implements Runnable {
    public final byte a;
    public final wf6 b;

    public uf6(wf6 wf6Var, byte b) {
        this.a = b;
        this.b = wf6Var;
    }

    @Override
    public final void run() {
        nm8 nm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wf6 wf6Var = this.b;
        switch (b) {
            case 0:
                nm8 nm8Var2 = wf6Var.a;
                if (nm8Var2 != null) {
                    nm8Var2.e();
                    return;
                }
                return;
            default:
                zkb zkbVar = wf6Var.c;
                if (zkbVar != null && wf6Var.U() && (nm8Var = wf6Var.a) != null && nm8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    zkbVar.S();
                    return;
                }
                return;
        }
    }
}
