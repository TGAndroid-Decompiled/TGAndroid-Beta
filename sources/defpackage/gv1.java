package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class gv1 implements aw1 {
    public final rx1 a;
    public final rx1 b;

    public gv1(rx1 rx1Var, rx1 rx1Var2) {
        this.b = rx1Var;
        this.a = rx1Var2;
    }

    @Override
    public final void l(boolean z, boolean z2) {
        int l7;
        x41 x41Var;
        int i;
        rx1 rx1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(rx1Var.a5);
            ArrayList arrayList2 = new ArrayList(rx1Var.c5.values());
            q51 q51Var = null;
            if (z2) {
                i = ((e) rx1Var).currentAccount;
                SharedPreferences sharedPreferences = kq7.w1(i).c4;
                if (rx1Var.a5.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + rx1Var.q6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + rx1Var.q6, ((Integer) rx1Var.a5.get(0)).intValue()).commit();
                }
                rx1Var.zd(0, true);
            } else {
                rx1Var.getNotificationCenter().k(e38.v0, Long.valueOf(rx1Var.q6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            q51 q51Var2 = rx1Var.T3;
            if (q51Var2 != null) {
                q51Var2.b();
            }
            rx1Var.U3 = true;
            int i2 = rx1Var.V3 + 1;
            rx1Var.V3 = i2;
            boolean z3 = rx1Var.B4;
            rx1 rx1Var2 = this.a;
            if (z3) {
                l7 = rx1Var2.l7();
            } else {
                l7 = rx1Var.l7();
            }
            int i3 = l7;
            if (!rx1Var.B4) {
                rx1Var2 = rx1Var;
            }
            ArrayList arrayList3 = new ArrayList(rx1Var2.a5);
            sna snaVar = new sna(this, z2, arrayList, arrayList2, i3, i2);
            fv1 fv1Var = new fv1(this, z2, arrayList3, i2);
            px1 px1Var = rx1Var.Na;
            if (rx1Var.getParentActivity() == null) {
                fv1Var.run();
            } else {
                if (z2) {
                    ?? n51Var = new n51(rx1Var.getParentActivity(), px1Var);
                    n51Var.g(2131624077, 28, 28, "Pin", "Line");
                    n51Var.b.setText(qo6.M0(2131746788, null));
                    n51Var.c.setText(qo6.M0(2131746787, null));
                    x41Var = n51Var;
                } else {
                    x41 x41Var2 = new x41(rx1Var.getParentActivity(), px1Var);
                    x41Var2.g(2131624077, 28, 28, "Pin", "Line");
                    x41Var2.b.setText(qo6.G(i3, "MessagesUnpinned", new Object[0]));
                    x41Var = x41Var2;
                }
                o51 o51Var = new o51(px1Var, rx1Var.getParentActivity(), true);
                o51Var.b = snaVar;
                o51Var.c = fv1Var;
                x41Var.setButton(o51Var);
                q51Var = q51.g(rx1Var, x41Var, 5000);
            }
            rx1Var.T3 = q51Var;
            return;
        }
        vh7 vh7Var = (vh7) rx1Var.c5.get(Integer.valueOf(rx1Var.e5));
        if (vh7Var == null) {
            vh7Var = (vh7) rx1Var.L6[0].get(rx1Var.e5);
        }
        rx1Var.Zc(vh7Var);
    }

    @Override
    public final void m(String str) {
        this.b.Da(str, false);
    }

    @Override
    public final void n(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }
}
