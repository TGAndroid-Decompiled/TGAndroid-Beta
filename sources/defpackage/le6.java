package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class le6 implements cxc {
    public final byte a;
    public final LaunchActivity b;

    public le6(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.I1;
                cq7.w1(launchActivity.S).M3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && ml6.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof ul6)) {
                    int b2 = ml6.b();
                    b61 b0 = b61.b0(lastFragment);
                    yj0 yj0Var = new yj0(b2 / 100.0f, lastFragment.getThemedColor(d7c.S5));
                    String M0 = uo6.M0(2131748354, null);
                    String a0 = uo6.a0("LowPowerEnabledSubtitle", null, 2131748355, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = uo6.M0(2131751358, null);
                    ad6 ad6Var = new ad6(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    z6c z6cVar = b0.c;
                    r51 r51Var = new r51(X, z6cVar);
                    r51Var.a.setImageDrawable(yj0Var);
                    r51Var.b.setText(M0);
                    r51Var.c.setText(a0);
                    s51 s51Var = new s51(z6cVar, b0.X(), true);
                    s51Var.e(M02);
                    s51Var.b = ad6Var;
                    r51Var.setButton(s51Var);
                    u51 b3 = b0.b(r51Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
