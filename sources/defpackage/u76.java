package defpackage;

import org.telegram.ui.LaunchActivity;
public final class u76 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final long c;
    public final tub d;

    public u76(yv1 yv1Var, long j, tub tubVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
        this.d = tubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tub tubVar = this.d;
        long j = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                u41.b0(yv1Var).I(2131624237, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j, "StarsSubscriptionCompletedText", tubVar.title))).k(true);
                return;
            default:
                u41.b0(yv1Var).I(2131624237, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j, "StarsSubscriptionCompletedText", tubVar.title))).k(true);
                return;
        }
    }
}
