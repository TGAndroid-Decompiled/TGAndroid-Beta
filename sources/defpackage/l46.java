package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l46 implements vhc {
    public final byte a;
    public final LaunchActivity b;

    public l46(LaunchActivity launchActivity, byte b) {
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
                fg7.s1(launchActivity.P).G3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && mb6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof ub6)) {
                    int b2 = mb6.b();
                    p31 b0 = p31.b0(lastFragment);
                    nh0 nh0Var = new nh0(b2 / 100.0f, lastFragment.getThemedColor(etb.Y5));
                    String M0 = ue6.M0(2131748461, null);
                    String a0 = ue6.a0("LowPowerEnabledSubtitle", null, 2131748462, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = ue6.M0(2131751392, null);
                    u26 u26Var = new u26(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    atb atbVar = b0.c;
                    e31 e31Var = new e31(X, atbVar);
                    e31Var.a.setImageDrawable(nh0Var);
                    e31Var.b.setText(M0);
                    e31Var.c.setText(a0);
                    f31 f31Var = new f31(atbVar, b0.X(), true);
                    f31Var.e(M02);
                    f31Var.b = u26Var;
                    e31Var.setButton(f31Var);
                    h31 b3 = b0.b(e31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
