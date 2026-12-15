package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t76 implements qmc {
    public final byte a;
    public final LaunchActivity b;

    public t76(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.D1;
                ij7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.D1;
                if (launchActivity.p0 != null && booleanValue && we6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof ef6)) {
                    int b2 = we6.b();
                    m41 b0 = m41.b0(lastFragment);
                    mi0 mi0Var = new mi0(b2 / 100.0f, lastFragment.getThemedColor(vxb.S5));
                    String M0 = fi6.M0(2131748433, null);
                    String a0 = fi6.a0("LowPowerEnabledSubtitle", null, 2131748434, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = fi6.M0(2131751394, null);
                    i66 i66Var = new i66(launchActivity, (byte) 11);
                    b0.getClass();
                    Context X = b0.X();
                    rxb rxbVar = b0.c;
                    b41 b41Var = new b41(X, rxbVar);
                    b41Var.a.setImageDrawable(mi0Var);
                    b41Var.b.setText(M0);
                    b41Var.c.setText(a0);
                    c41 c41Var = new c41(rxbVar, b0.X(), true);
                    c41Var.e(M02);
                    c41Var.b = i66Var;
                    b41Var.setButton(c41Var);
                    e41 b3 = b0.b(b41Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
