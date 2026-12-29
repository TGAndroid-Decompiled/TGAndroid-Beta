package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k86 implements ubf {
    public final byte a;
    public final LaunchActivity b;

    public k86(LaunchActivity launchActivity, byte b) {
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
                k2d k2dVar = (k2d) obj;
                String str = LaunchActivity.I1;
                mk7.w1(launchActivity.S).L3(null, k2dVar, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && tuh.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof of6)) {
                    int b2 = tuh.b();
                    v41 b0 = v41.b0(lastFragment);
                    cj0 cj0Var = new cj0(b2 / 100.0f, lastFragment.getThemedColor(yle.S5));
                    String M0 = fj6.M0(2131748321, null);
                    String a0 = fj6.a0("LowPowerEnabledSubtitle", null, 2131748322, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = fj6.M0(2131751358, null);
                    t66 t66Var = new t66(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    ule uleVar = b0.c;
                    l41 l41Var = new l41(X, uleVar);
                    l41Var.a.setImageDrawable(cj0Var);
                    l41Var.b.setText(M0);
                    l41Var.c.setText(a0);
                    m41 m41Var = new m41(uleVar, b0.X(), true);
                    m41Var.e(M02);
                    m41Var.b = t66Var;
                    l41Var.setButton(m41Var);
                    o41 b3 = b0.b(l41Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
