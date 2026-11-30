package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l26 implements gfc {
    public final byte a;
    public final LaunchActivity b;

    public l26(LaunchActivity launchActivity, byte b) {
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
                ce7.s1(launchActivity.P).G3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && l96.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof t96)) {
                    int b2 = l96.b();
                    e31 b0 = e31.b0(lastFragment);
                    dh0 dh0Var = new dh0(b2 / 100.0f, lastFragment.getThemedColor(pqb.Y5));
                    String M0 = sc6.M0(2131748461, null);
                    String a0 = sc6.a0("LowPowerEnabledSubtitle", null, 2131748462, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = sc6.M0(2131751392, null);
                    u06 u06Var = new u06(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    kqb kqbVar = b0.c;
                    t21 t21Var = new t21(X, kqbVar);
                    t21Var.a.setImageDrawable(dh0Var);
                    t21Var.b.setText(M0);
                    t21Var.c.setText(a0);
                    u21 u21Var = new u21(kqbVar, b0.X(), true);
                    u21Var.e(M02);
                    u21Var.b = u06Var;
                    t21Var.setButton(u21Var);
                    w21 b3 = b0.b(t21Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
