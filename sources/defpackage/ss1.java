package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ss1 implements mt1 {
    public final cv1 a;
    public final cv1 b;

    public ss1(cv1 cv1Var, cv1 cv1Var2) {
        this.b = cv1Var;
        this.a = cv1Var2;
    }

    @Override
    public final void E(boolean z, boolean z2) {
        int a7;
        d21 d21Var;
        int i;
        cv1 cv1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(cv1Var.V4);
            ArrayList arrayList2 = new ArrayList(cv1Var.X4.values());
            w21 w21Var = null;
            if (z2) {
                i = ((e) cv1Var).currentAccount;
                SharedPreferences sharedPreferences = ef7.s1(i).X3;
                if (cv1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + cv1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + cv1Var.l6, ((Integer) cv1Var.V4.get(0)).intValue()).commit();
                }
                cv1Var.fd(0, true);
            } else {
                cv1Var.getNotificationCenter().k(lq7.t0, Long.valueOf(cv1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            w21 w21Var2 = cv1Var.P3;
            if (w21Var2 != null) {
                w21Var2.b();
            }
            cv1Var.Q3 = true;
            int i2 = cv1Var.R3 + 1;
            cv1Var.R3 = i2;
            boolean z3 = cv1Var.x4;
            cv1 cv1Var2 = this.a;
            if (z3) {
                a7 = cv1Var2.a7();
            } else {
                a7 = cv1Var.a7();
            }
            int i3 = a7;
            if (!cv1Var.x4) {
                cv1Var2 = cv1Var;
            }
            ArrayList arrayList3 = new ArrayList(cv1Var2.V4);
            d9a d9aVar = new d9a(this, z2, arrayList, arrayList2, i3, i2);
            rs1 rs1Var = new rs1(this, z2, arrayList3, i2);
            av1 av1Var = cv1Var.Da;
            if (cv1Var.getParentActivity() == null) {
                rs1Var.run();
            } else {
                if (z2) {
                    t21 t21Var = new t21(cv1Var.getParentActivity(), av1Var);
                    t21Var.g(2131624061, 28, 28, "Pin", "Line");
                    t21Var.b.setText(xd6.M0(2131746943, null));
                    t21Var.c.setText(xd6.M0(2131746942, null));
                    d21Var = t21Var;
                } else {
                    d21 d21Var2 = new d21(cv1Var.getParentActivity(), av1Var);
                    d21Var2.g(2131624061, 28, 28, "Pin", "Line");
                    d21Var2.b.setText(xd6.G(i3, "MessagesUnpinned", new Object[0]));
                    d21Var = d21Var2;
                }
                u21 u21Var = new u21(av1Var, cv1Var.getParentActivity(), true);
                u21Var.b = d9aVar;
                u21Var.c = rs1Var;
                d21Var.setButton(u21Var);
                w21Var = w21.g(cv1Var, d21Var, 5000);
            }
            cv1Var.P3 = w21Var;
            return;
        }
        a77 a77Var = (a77) cv1Var.X4.get(Integer.valueOf(cv1Var.Z4));
        if (a77Var == null) {
            a77Var = (a77) cv1Var.G6[0].get(cv1Var.Z4);
        }
        cv1Var.Ic(a77Var);
    }

    @Override
    public final void N(String str) {
        this.b.ra(str, false);
    }

    @Override
    public final void a0(int i) {
        this.b.I(i, 0, 0, 0, true, true);
    }
}
