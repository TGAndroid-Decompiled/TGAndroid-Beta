package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h86 implements d8f {
    public final byte a;
    public final LaunchActivity b;

    public h86(LaunchActivity launchActivity, byte b) {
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
                qzc qzcVar = (qzc) obj;
                String str = LaunchActivity.I1;
                gj7.w1(launchActivity.S).N3(null, qzcVar, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && crh.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof kf6)) {
                    int b2 = crh.b();
                    u41 b0 = u41.b0(lastFragment);
                    cj0 cj0Var = new cj0(b2 / 100.0f, lastFragment.getThemedColor(aje.S5));
                    String M0 = ki6.M0(2131748354, null);
                    String a0 = ki6.a0("LowPowerEnabledSubtitle", null, 2131748355, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = ki6.M0(2131751358, null);
                    q66 q66Var = new q66(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    wie wieVar = b0.c;
                    k41 k41Var = new k41(X, wieVar);
                    k41Var.a.setImageDrawable(cj0Var);
                    k41Var.b.setText(M0);
                    k41Var.c.setText(a0);
                    l41 l41Var = new l41(wieVar, b0.X(), true);
                    l41Var.e(M02);
                    l41Var.b = q66Var;
                    k41Var.setButton(l41Var);
                    n41 b3 = b0.b(k41Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
