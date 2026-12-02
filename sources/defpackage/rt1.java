package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rt1 implements lu1 {
    public final bw1 a;
    public final bw1 b;

    public rt1(bw1 bw1Var, bw1 bw1Var2) {
        this.b = bw1Var;
        this.a = bw1Var2;
    }

    @Override
    public final void b(boolean z, boolean z2) {
        int b7;
        a31 a31Var;
        int i;
        bw1 bw1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(bw1Var.V4);
            ArrayList arrayList2 = new ArrayList(bw1Var.X4.values());
            t31 t31Var = null;
            if (z2) {
                i = ((e) bw1Var).currentAccount;
                SharedPreferences sharedPreferences = zg7.s1(i).X3;
                if (bw1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + bw1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + bw1Var.l6, ((Integer) bw1Var.V4.get(0)).intValue()).commit();
                }
                bw1Var.gd(0, true);
            } else {
                bw1Var.getNotificationCenter().k(es7.t0, Long.valueOf(bw1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            t31 t31Var2 = bw1Var.P3;
            if (t31Var2 != null) {
                t31Var2.b();
            }
            bw1Var.Q3 = true;
            int i2 = bw1Var.R3 + 1;
            bw1Var.R3 = i2;
            boolean z3 = bw1Var.x4;
            bw1 bw1Var2 = this.a;
            if (z3) {
                b7 = bw1Var2.b7();
            } else {
                b7 = bw1Var.b7();
            }
            int i3 = b7;
            if (!bw1Var.x4) {
                bw1Var2 = bw1Var;
            }
            ArrayList arrayList3 = new ArrayList(bw1Var2.V4);
            waa waaVar = new waa(this, z2, arrayList, arrayList2, i3, i2);
            qt1 qt1Var = new qt1(this, z2, arrayList3, i2);
            zv1 zv1Var = bw1Var.Da;
            if (bw1Var.getParentActivity() == null) {
                qt1Var.run();
            } else {
                if (z2) {
                    q31 q31Var = new q31(bw1Var.getParentActivity(), zv1Var);
                    q31Var.g(2131624061, 28, 28, "Pin", "Line");
                    q31Var.b.setText(pf6.M0(2131746938, null));
                    q31Var.c.setText(pf6.M0(2131746937, null));
                    a31Var = q31Var;
                } else {
                    a31 a31Var2 = new a31(bw1Var.getParentActivity(), zv1Var);
                    a31Var2.g(2131624061, 28, 28, "Pin", "Line");
                    a31Var2.b.setText(pf6.G(i3, "MessagesUnpinned", new Object[0]));
                    a31Var = a31Var2;
                }
                r31 r31Var = new r31(zv1Var, bw1Var.getParentActivity(), true);
                r31Var.b = waaVar;
                r31Var.c = qt1Var;
                a31Var.setButton(r31Var);
                t31Var = t31.g(bw1Var, a31Var, 5000);
            }
            bw1Var.P3 = t31Var;
            return;
        }
        t87 t87Var = (t87) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4));
        if (t87Var == null) {
            t87Var = (t87) bw1Var.G6[0].get(bw1Var.Z4);
        }
        bw1Var.Jc(t87Var);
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
