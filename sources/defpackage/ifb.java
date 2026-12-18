package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ifb implements Runnable {
    public final byte a;
    public final jz0[] b;
    public final long c;

    public ifb(jz0[] jz0VarArr, long j, byte b) {
        this.a = b;
        this.b = jz0VarArr;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        jz0[] jz0VarArr = this.b;
        switch (b) {
            case 0:
                jz0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(zw1.ka(j));
                    return;
                }
                return;
            case 1:
                jz0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new fc(j));
                    return;
                }
                return;
            case 2:
                jz0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.i3(j));
                    return;
                }
                return;
            case 3:
                jz0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.i3(j));
                    return;
                }
                return;
            case 4:
                jz0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.i3(j));
                    return;
                }
                return;
            case 5:
                jz0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(zw1.ka(j));
                    return;
                }
                return;
            default:
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(zw1.ka(j));
                    return;
                }
                return;
        }
    }
}
