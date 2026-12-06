package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class pe6 implements Runnable {
    public final byte a;
    public final re6 b;

    public pe6(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override
    public final void run() {
        gl8 gl8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        re6 re6Var = this.b;
        switch (b) {
            case 0:
                gl8 gl8Var2 = re6Var.a;
                if (gl8Var2 != null) {
                    gl8Var2.e();
                    return;
                }
                return;
            default:
                dkb dkbVar = re6Var.c;
                if (dkbVar != null && re6Var.U() && (gl8Var = re6Var.a) != null && gl8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    dkbVar.S();
                    return;
                }
                return;
        }
    }
}
