package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class t0b implements Runnable {
    public final byte a;
    public final sy0[] b;
    public final long c;

    public t0b(sy0[] sy0VarArr, long j, byte b) {
        this.a = b;
        this.b = sy0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sy0[] sy0VarArr = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wu1.ra(j));
                    return;
                }
                return;
            case 1:
                sy0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    return;
                }
                return;
            case 2:
                sy0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                sy0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 4:
                sy0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 5:
                sy0VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(wu1.ra(j));
                    return;
                }
                return;
            default:
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(wu1.ra(j));
                    return;
                }
                return;
        }
    }
}
