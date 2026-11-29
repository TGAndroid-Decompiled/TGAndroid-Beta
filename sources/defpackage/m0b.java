package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class m0b implements Runnable {
    public final byte a;
    public final my0[] b;
    public final long c;

    public m0b(my0[] my0VarArr, long j, byte b) {
        this.a = b;
        this.b = my0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        my0[] my0VarArr = this.b;
        switch (b) {
            case 0:
                my0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(zv1.ha(j));
                    return;
                }
                return;
            case 1:
                my0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new cc(j));
                    return;
                }
                return;
            case 2:
                my0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.S2(j));
                    return;
                }
                return;
            case 3:
                my0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.S2(j));
                    return;
                }
                return;
            case 4:
                my0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.S2(j));
                    return;
                }
                return;
            case 5:
                my0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(zv1.ha(j));
                    return;
                }
                return;
            default:
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(zv1.ha(j));
                    return;
                }
                return;
        }
    }
}
