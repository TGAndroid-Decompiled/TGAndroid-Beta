package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q56 implements fkc {
    public final byte a;
    public final LaunchActivity b;

    public q56(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj;
                String str = LaunchActivity.C1;
                kh7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && rc6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof zc6)) {
                    int b2 = rc6.b();
                    c41 b0 = c41.b0(lastFragment);
                    bi0 bi0Var = new bi0(b2 / 100.0f, lastFragment.getThemedColor(lvb.Y5));
                    String M0 = ag6.M0(2131748458, null);
                    String a0 = ag6.a0("LowPowerEnabledSubtitle", null, 2131748459, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = ag6.M0(2131751392, null);
                    z36 z36Var = new z36(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    hvb hvbVar = b0.c;
                    r31 r31Var = new r31(X, hvbVar);
                    r31Var.a.setImageDrawable(bi0Var);
                    r31Var.b.setText(M0);
                    r31Var.c.setText(a0);
                    s31 s31Var = new s31(hvbVar, b0.X(), true);
                    s31Var.e(M02);
                    s31Var.b = z36Var;
                    r31Var.setButton(s31Var);
                    u31 b3 = b0.b(r31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
