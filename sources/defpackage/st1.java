package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class st1 implements mu1 {
    public final cw1 a;
    public final cw1 b;

    public st1(cw1 cw1Var, cw1 cw1Var2) {
        this.b = cw1Var;
        this.a = cw1Var2;
    }

    @Override
    public final void b(boolean z, boolean z2) {
        int b7;
        b31 b31Var;
        int i;
        cw1 cw1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(cw1Var.V4);
            ArrayList arrayList2 = new ArrayList(cw1Var.X4.values());
            u31 u31Var = null;
            if (z2) {
                i = ((e) cw1Var).currentAccount;
                SharedPreferences sharedPreferences = ah7.s1(i).Z3;
                if (cw1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + cw1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + cw1Var.l6, ((Integer) cw1Var.V4.get(0)).intValue()).commit();
                }
                cw1Var.gd(0, true);
            } else {
                cw1Var.getNotificationCenter().k(es7.t0, Long.valueOf(cw1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            u31 u31Var2 = cw1Var.P3;
            if (u31Var2 != null) {
                u31Var2.b();
            }
            cw1Var.Q3 = true;
            int i2 = cw1Var.R3 + 1;
            cw1Var.R3 = i2;
            boolean z3 = cw1Var.x4;
            cw1 cw1Var2 = this.a;
            if (z3) {
                b7 = cw1Var2.b7();
            } else {
                b7 = cw1Var.b7();
            }
            int i3 = b7;
            if (!cw1Var.x4) {
                cw1Var2 = cw1Var;
            }
            ArrayList arrayList3 = new ArrayList(cw1Var2.V4);
            waa waaVar = new waa(this, z2, arrayList, arrayList2, i3, i2);
            rt1 rt1Var = new rt1(this, z2, arrayList3, i2);
            aw1 aw1Var = cw1Var.Da;
            if (cw1Var.getParentActivity() == null) {
                rt1Var.run();
            } else {
                if (z2) {
                    r31 r31Var = new r31(cw1Var.getParentActivity(), aw1Var);
                    r31Var.g(2131624061, 28, 28, "Pin", "Line");
                    r31Var.b.setText(qf6.M0(2131746938, null));
                    r31Var.c.setText(qf6.M0(2131746937, null));
                    b31Var = r31Var;
                } else {
                    b31 b31Var2 = new b31(cw1Var.getParentActivity(), aw1Var);
                    b31Var2.g(2131624061, 28, 28, "Pin", "Line");
                    b31Var2.b.setText(qf6.G(i3, "MessagesUnpinned", new Object[0]));
                    b31Var = b31Var2;
                }
                s31 s31Var = new s31(aw1Var, cw1Var.getParentActivity(), true);
                s31Var.b = waaVar;
                s31Var.c = rt1Var;
                b31Var.setButton(s31Var);
                u31Var = u31.g(cw1Var, b31Var, 5000);
            }
            cw1Var.P3 = u31Var;
            return;
        }
        u87 u87Var = (u87) cw1Var.X4.get(Integer.valueOf(cw1Var.Z4));
        if (u87Var == null) {
            u87Var = (u87) cw1Var.G6[0].get(cw1Var.Z4);
        }
        cw1Var.Ic(u87Var);
    }

    @Override
    public final void h(String str) {
        this.b.sa(str, false);
    }

    @Override
    public final void j(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
