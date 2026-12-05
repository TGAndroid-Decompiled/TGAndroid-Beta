package defpackage;

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;
public final class ke6 implements Runnable {
    public final byte a;
    public final me6 b;

    public ke6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override
    public final void run() {
        zk8 zk8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                zk8 zk8Var2 = me6Var.a;
                if (zk8Var2 != null) {
                    zk8Var2.e();
                    return;
                }
                return;
            default:
                ujb ujbVar = me6Var.c;
                if (ujbVar != null && me6Var.L() && (zk8Var = me6Var.a) != null && zk8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ujbVar.S();
                    return;
                }
                return;
        }
    }
}
