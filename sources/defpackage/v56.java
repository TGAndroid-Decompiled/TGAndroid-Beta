package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v56 implements mkc {
    public final byte a;
    public final LaunchActivity b;

    public v56(LaunchActivity launchActivity, byte b) {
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
                qh7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && wc6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof ed6)) {
                    int b2 = wc6.b();
                    h41 b0 = h41.b0(lastFragment);
                    gi0 gi0Var = new gi0(b2 / 100.0f, lastFragment.getThemedColor(svb.Y5));
                    String M0 = fg6.M0(2131748459, null);
                    String a0 = fg6.a0("LowPowerEnabledSubtitle", null, 2131748460, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = fg6.M0(2131751393, null);
                    e46 e46Var = new e46(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    nvb nvbVar = b0.c;
                    w31 w31Var = new w31(X, nvbVar);
                    w31Var.a.setImageDrawable(gi0Var);
                    w31Var.b.setText(M0);
                    w31Var.c.setText(a0);
                    x31 x31Var = new x31(nvbVar, b0.X(), true);
                    x31Var.e(M02);
                    x31Var.b = e46Var;
                    w31Var.setButton(x31Var);
                    z31 b3 = b0.b(w31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
