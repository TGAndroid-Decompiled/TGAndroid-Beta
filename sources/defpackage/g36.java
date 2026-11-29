package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g36 implements rfc {
    public final byte a;
    public final LaunchActivity b;

    public g36(LaunchActivity launchActivity, byte b) {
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
                ye7.t1(launchActivity.P).H3(null, user, null, 0, null, false, false);
                return;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.C1;
                if (launchActivity.p0 != null && booleanValue && ga6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof oa6)) {
                    int b2 = ga6.b();
                    d41 b0 = d41.b0(lastFragment);
                    di0 di0Var = new di0(b2 / 100.0f, lastFragment.getThemedColor(brb.Y5));
                    String M0 = nd6.M0(2131748437, null);
                    String a0 = nd6.a0("LowPowerEnabledSubtitle", null, 2131748438, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = nd6.M0(2131751368, null);
                    p16 p16Var = new p16(launchActivity, (byte) 9);
                    b0.getClass();
                    Context X = b0.X();
                    wqb wqbVar = b0.c;
                    s31 s31Var = new s31(X, wqbVar);
                    s31Var.a.setImageDrawable(di0Var);
                    s31Var.b.setText(M0);
                    s31Var.c.setText(a0);
                    t31 t31Var = new t31(wqbVar, b0.X(), true);
                    t31Var.e(M02);
                    t31Var.b = p16Var;
                    s31Var.setButton(t31Var);
                    v31 b3 = b0.b(s31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    return;
                }
                return;
        }
    }
}
