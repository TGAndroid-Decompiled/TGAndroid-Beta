package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ghb implements Runnable {
    public final byte a;
    public final i01[] b;
    public final long c;

    public ghb(i01[] i01VarArr, long j, byte b) {
        this.a = b;
        this.b = i01VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        i01[] i01VarArr = this.b;
        switch (b) {
            case 0:
                i01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yx1.na(j));
                    return;
                }
                return;
            case 1:
                i01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    return;
                }
                return;
            case 2:
                i01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                i01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 4:
                i01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 5:
                i01VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(yx1.na(j));
                    return;
                }
                return;
            default:
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(yx1.na(j));
                    return;
                }
                return;
        }
    }
}
