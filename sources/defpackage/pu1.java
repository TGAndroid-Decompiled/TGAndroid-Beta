package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class pu1 implements jv1 {
    public final zw1 a;
    public final zw1 b;

    public pu1(zw1 zw1Var, zw1 zw1Var2) {
        this.b = zw1Var;
        this.a = zw1Var2;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        int h7;
        d41 d41Var;
        int i;
        zw1 zw1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(zw1Var.Y4);
            ArrayList arrayList2 = new ArrayList(zw1Var.a5.values());
            w41 w41Var = null;
            if (z2) {
                i = ((e) zw1Var).currentAccount;
                SharedPreferences sharedPreferences = ep7.s1(i).c4;
                if (zw1Var.Y4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + zw1Var.o6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + zw1Var.o6, ((Integer) zw1Var.Y4.get(0)).intValue()).commit();
                }
                zw1Var.od(0, true);
            } else {
                zw1Var.getNotificationCenter().k(v18.v0, Long.valueOf(zw1Var.o6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            w41 w41Var2 = zw1Var.S3;
            if (w41Var2 != null) {
                w41Var2.b();
            }
            zw1Var.T3 = true;
            int i2 = zw1Var.U3 + 1;
            zw1Var.U3 = i2;
            boolean z3 = zw1Var.A4;
            zw1 zw1Var2 = this.a;
            if (z3) {
                h7 = zw1Var2.h7();
            } else {
                h7 = zw1Var.h7();
            }
            int i3 = h7;
            if (!zw1Var.A4) {
                zw1Var2 = zw1Var;
            }
            ArrayList arrayList3 = new ArrayList(zw1Var2.Y4);
            hma hmaVar = new hma(this, z2, arrayList, arrayList2, i3, i2);
            ou1 ou1Var = new ou1(this, z2, arrayList3, i2);
            xw1 xw1Var = zw1Var.Ka;
            if (zw1Var.getParentActivity() == null) {
                ou1Var.run();
            } else {
                if (z2) {
                    t41 t41Var = new t41(zw1Var.getParentActivity(), xw1Var);
                    t41Var.g(2131624076, 28, 28, "Pin", "Line");
                    t41Var.b.setText(on6.M0(2131746830, null));
                    t41Var.c.setText(on6.M0(2131746829, null));
                    d41Var = t41Var;
                } else {
                    d41 d41Var2 = new d41(zw1Var.getParentActivity(), xw1Var);
                    d41Var2.g(2131624076, 28, 28, "Pin", "Line");
                    d41Var2.b.setText(on6.G(i3, "MessagesUnpinned", new Object[0]));
                    d41Var = d41Var2;
                }
                u41 u41Var = new u41(xw1Var, zw1Var.getParentActivity(), true);
                u41Var.b = hmaVar;
                u41Var.c = ou1Var;
                d41Var.setButton(u41Var);
                w41Var = w41.g(zw1Var, d41Var, 5000);
            }
            zw1Var.S3 = w41Var;
            return;
        }
        ug7 ug7Var = (ug7) zw1Var.a5.get(Integer.valueOf(zw1Var.c5));
        if (ug7Var == null) {
            ug7Var = (ug7) zw1Var.J6[0].get(zw1Var.c5);
        }
        zw1Var.Pc(ug7Var);
    }

    @Override
    public final void u(String str) {
        this.b.wa(str, false);
    }

    @Override
    public final void z(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }
}
