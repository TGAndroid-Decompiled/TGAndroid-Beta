package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g56 implements qic {
    public final byte a;
    public final LaunchActivity b;

    public g56(LaunchActivity launchActivity, byte b) {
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
                zg7.s1(launchActivity.P).F3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && gc6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof oc6)) {
                    int b2 = gc6.b();
                    b41 b0 = b41.b0(lastFragment);
                    ai0 ai0Var = new ai0(b2 / 100.0f, lastFragment.getThemedColor(xtb.Y5));
                    String M0 = pf6.M0(2131748458, null);
                    String a0 = pf6.a0("LowPowerEnabledSubtitle", null, 2131748459, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = pf6.M0(2131751392, null);
                    p36 p36Var = new p36(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    stb stbVar = b0.c;
                    q31 q31Var = new q31(X, stbVar);
                    q31Var.a.setImageDrawable(ai0Var);
                    q31Var.b.setText(M0);
                    q31Var.c.setText(a0);
                    r31 r31Var = new r31(stbVar, b0.X(), true);
                    r31Var.e(M02);
                    r31Var.b = p36Var;
                    q31Var.setButton(r31Var);
                    t31 b3 = b0.b(q31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
