package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ed6 implements yvc {
    public final byte a;
    public final LaunchActivity b;

    public ed6(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.G1;
                ep7.s1(launchActivity.S).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.G1;
                if (launchActivity.s0 != null && booleanValue && fk6.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof nk6)) {
                    int b2 = fk6.b();
                    d51 b0 = d51.b0(lastFragment);
                    yi0 yi0Var = new yi0(b2 / 100.0f, lastFragment.getThemedColor(j6c.S5));
                    String M0 = on6.M0(2131748397, null);
                    String a0 = on6.a0("LowPowerEnabledSubtitle", null, 2131748398, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = on6.M0(2131751394, null);
                    sb6 sb6Var = new sb6(launchActivity, (byte) 11);
                    b0.getClass();
                    Context X = b0.X();
                    f6c f6cVar = b0.c;
                    t41 t41Var = new t41(X, f6cVar);
                    t41Var.a.setImageDrawable(yi0Var);
                    t41Var.b.setText(M0);
                    t41Var.c.setText(a0);
                    u41 u41Var = new u41(f6cVar, b0.X(), true);
                    u41Var.e(M02);
                    u41Var.b = sb6Var;
                    t41Var.setButton(u41Var);
                    w41 b3 = b0.b(t41Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
