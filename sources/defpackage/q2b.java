package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class q2b implements Runnable {
    public final byte a;
    public final yx0[] b;
    public final long c;

    public q2b(yx0[] yx0VarArr, long j, byte b) {
        this.a = b;
        this.b = yx0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yx0[] yx0VarArr = this.b;
        switch (b) {
            case 0:
                yx0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ov1.fa(j));
                    return;
                }
                return;
            case 1:
                yx0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new bc(j));
                    return;
                }
                return;
            case 2:
                yx0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.P2(j));
                    return;
                }
                return;
            case 3:
                yx0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.P2(j));
                    return;
                }
                return;
            case 4:
                yx0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.P2(j));
                    return;
                }
                return;
            case 5:
                yx0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(ov1.fa(j));
                    return;
                }
                return;
            default:
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(ov1.fa(j));
                    return;
                }
                return;
        }
    }
}
