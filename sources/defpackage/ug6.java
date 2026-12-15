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
        jn8 jn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                jn8 jn8Var2 = wg6Var.a;
                if (jn8Var2 != null) {
                    jn8Var2.e();
                    return;
                }
                return;
            default:
                smb smbVar = wg6Var.c;
                if (smbVar != null && wg6Var.J0() && (jn8Var = wg6Var.a) != null && jn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    smbVar.S();
                    return;
                }
                return;
        }
    }
}
