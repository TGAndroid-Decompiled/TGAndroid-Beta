package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ge6 implements qhe {
    public final byte a;
    public final LaunchActivity b;

    public ge6(LaunchActivity launchActivity, byte b) {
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
                kq7.w1(launchActivity.S).N3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && il6.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof ql6)) {
                    int b2 = il6.b();
                    x51 b0 = x51.b0(lastFragment);
                    vj0 vj0Var = new vj0(b2 / 100.0f, lastFragment.getThemedColor(ord.S5));
                    String M0 = qo6.M0(2131748354, null);
                    String a0 = qo6.a0("LowPowerEnabledSubtitle", null, 2131748355, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = qo6.M0(2131751358, null);
                    vc6 vc6Var = new vc6(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    krd krdVar = b0.c;
                    n51 n51Var = new n51(X, krdVar);
                    n51Var.a.setImageDrawable(vj0Var);
                    n51Var.b.setText(M0);
                    n51Var.c.setText(a0);
                    o51 o51Var = new o51(krdVar, b0.X(), true);
                    o51Var.e(M02);
                    o51Var.b = vc6Var;
                    n51Var.setButton(o51Var);
                    q51 b3 = b0.b(n51Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
