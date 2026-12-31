package defpackage;

import org.telegram.ui.LaunchActivity;
public final class m46 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final long c;
    public final iqb d;

    public m46(wu1 wu1Var, long j, iqb iqbVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = j;
        this.d = iqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.d;
        long j = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                j41.b0(wu1Var).I(2131624237, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j, "StarsSubscriptionCompletedText", iqbVar.title))).k(true);
                return;
            default:
                j41.b0(wu1Var).I(2131624237, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j, "StarsSubscriptionCompletedText", iqbVar.title))).k(true);
                return;
        }
    }
}
