package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a56 implements yjf {
    public final byte a;
    public final LaunchActivity b;

    public a56(LaunchActivity launchActivity, byte b) {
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
                s8d s8dVar = (s8d) obj;
                String str = LaunchActivity.I1;
                gg7.w1(launchActivity.S).L3(null, s8dVar, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && a3i.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof ac6)) {
                    int b2 = a3i.b();
                    j41 b0 = j41.b0(lastFragment);
                    wi0 wi0Var = new wi0(b2 / 100.0f, lastFragment.getThemedColor(ave.S5));
                    String M0 = rf6.M0(2131748321, null);
                    String a0 = rf6.a0("LowPowerEnabledSubtitle", null, 2131748322, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = rf6.M0(2131751358, null);
                    i36 i36Var = new i36(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    wue wueVar = b0.c;
                    z31 z31Var = new z31(X, wueVar);
                    z31Var.a.setImageDrawable(wi0Var);
                    z31Var.b.setText(M0);
                    z31Var.c.setText(a0);
                    a41 a41Var = new a41(wueVar, b0.X(), true);
                    a41Var.e(M02);
                    a41Var.b = i36Var;
                    z31Var.setButton(a41Var);
                    c41 b3 = b0.b(z31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
