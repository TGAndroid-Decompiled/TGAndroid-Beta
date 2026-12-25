package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hgb implements Runnable {
    public final byte a;
    public final h01[] b;
    public final long c;

    public hgb(h01[] h01VarArr, long j, byte b) {
        this.a = b;
        this.b = h01VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wx1.oa(j));
                    return;
                }
                return;
            case 1:
                h01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    return;
                }
                return;
            case 2:
                h01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                h01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 4:
                h01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 5:
                h01VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(wx1.oa(j));
                    return;
                }
                return;
            default:
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(wx1.oa(j));
                    return;
                }
                return;
        }
    }
}
