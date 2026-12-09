package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c76 implements glc {
    public final byte a;
    public final LaunchActivity b;

    public c76(LaunchActivity launchActivity, byte b) {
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
                xi7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && be6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof je6)) {
                    int b2 = be6.b();
                    m41 b0 = m41.b0(lastFragment);
                    li0 li0Var = new li0(b2 / 100.0f, lastFragment.getThemedColor(nwb.Y5));
                    String M0 = kh6.M0(2131748450, null);
                    String a0 = kh6.a0("LowPowerEnabledSubtitle", null, 2131748451, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = kh6.M0(2131751393, null);
                    k56 k56Var = new k56(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    iwb iwbVar = b0.c;
                    b41 b41Var = new b41(X, iwbVar);
                    b41Var.a.setImageDrawable(li0Var);
                    b41Var.b.setText(M0);
                    b41Var.c.setText(a0);
                    c41 c41Var = new c41(iwbVar, b0.X(), true);
                    c41Var.e(M02);
                    c41Var.b = k56Var;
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
