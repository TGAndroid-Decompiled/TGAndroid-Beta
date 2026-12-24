package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class i9b implements Runnable {
    public final byte a;
    public final ry0[] b;
    public final long c;

    public i9b(ry0[] ry0VarArr, long j, byte b) {
        this.a = b;
        this.b = ry0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ry0[] ry0VarArr = this.b;
        switch (b) {
            case 0:
                ry0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(zv1.fa(j));
                    return;
                }
                return;
            case 1:
                ry0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    return;
                }
                return;
            case 2:
                ry0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.d3(j));
                    return;
                }
                return;
            case 3:
                ry0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.d3(j));
                    return;
                }
                return;
            case 4:
                ry0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.d3(j));
                    return;
                }
                return;
            case 5:
                ry0VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(zv1.fa(j));
                    return;
                }
                return;
            default:
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(zv1.fa(j));
                    return;
                }
                return;
        }
    }
}
