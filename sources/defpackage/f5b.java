package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class f5b implements Runnable {
    public final byte a;
    public final qy0[] b;
    public final long c;

    public f5b(qy0[] qy0VarArr, long j, byte b) {
        this.a = b;
        this.b = qy0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qy0[] qy0VarArr = this.b;
        switch (b) {
            case 0:
                qy0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(gw1.ga(j));
                    return;
                }
                return;
            case 1:
                qy0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new ec(j));
                    return;
                }
                return;
            case 2:
                qy0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.a3(j));
                    return;
                }
                return;
            case 3:
                qy0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.a3(j));
                    return;
                }
                return;
            case 4:
                qy0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.a3(j));
                    return;
                }
                return;
            case 5:
                qy0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(gw1.ga(j));
                    return;
                }
                return;
            default:
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(gw1.ga(j));
                    return;
                }
                return;
        }
    }
}
