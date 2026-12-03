package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h56 implements qic {
    public final byte a;
    public final LaunchActivity b;

    public h56(LaunchActivity launchActivity, byte b) {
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
                ah7.s1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && hc6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof pc6)) {
                    int b2 = hc6.b();
                    c41 b0 = c41.b0(lastFragment);
                    bi0 bi0Var = new bi0(b2 / 100.0f, lastFragment.getThemedColor(wtb.Y5));
                    String M0 = qf6.M0(2131748458, null);
                    String a0 = qf6.a0("LowPowerEnabledSubtitle", null, 2131748459, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = qf6.M0(2131751392, null);
                    q36 q36Var = new q36(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    stb stbVar = b0.c;
                    r31 r31Var = new r31(X, stbVar);
                    r31Var.a.setImageDrawable(bi0Var);
                    r31Var.b.setText(M0);
                    r31Var.c.setText(a0);
                    s31 s31Var = new s31(stbVar, b0.X(), true);
                    s31Var.e(M02);
                    s31Var.b = q36Var;
                    r31Var.setButton(s31Var);
                    u31 b3 = b0.b(r31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
