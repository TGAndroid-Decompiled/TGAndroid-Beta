package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qt1 implements ju1 {
    public final zv1 a;
    public final zv1 b;

    public qt1(zv1 zv1Var, zv1 zv1Var2) {
        this.b = zv1Var;
        this.a = zv1Var2;
    }

    @Override
    public final void E(boolean z, boolean z2) {
        int c7;
        c31 c31Var;
        int i;
        zv1 zv1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(zv1Var.V4);
            ArrayList arrayList2 = new ArrayList(zv1Var.X4.values());
            v31 v31Var = null;
            if (z2) {
                i = ((e) zv1Var).currentAccount;
                SharedPreferences sharedPreferences = ye7.t1(i).X3;
                if (zv1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + zv1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + zv1Var.l6, ((Integer) zv1Var.V4.get(0)).intValue()).commit();
                }
                zv1Var.hd(0, true);
            } else {
                zv1Var.getNotificationCenter().k(op7.t0, Long.valueOf(zv1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            v31 v31Var2 = zv1Var.P3;
            if (v31Var2 != null) {
                v31Var2.b();
            }
            zv1Var.Q3 = true;
            int i2 = zv1Var.R3 + 1;
            zv1Var.R3 = i2;
            boolean z3 = zv1Var.x4;
            zv1 zv1Var2 = this.a;
            if (z3) {
                c7 = zv1Var2.c7();
            } else {
                c7 = zv1Var.c7();
            }
            int i3 = c7;
            if (!zv1Var.x4) {
                zv1Var2 = zv1Var;
            }
            ArrayList arrayList3 = new ArrayList(zv1Var2.V4);
            d8a d8aVar = new d8a(this, z2, arrayList, arrayList2, i3, i2);
            pt1 pt1Var = new pt1(this, z2, arrayList3, i2);
            xv1 xv1Var = zv1Var.Ca;
            if (zv1Var.getParentActivity() == null) {
                pt1Var.run();
            } else {
                if (z2) {
                    s31 s31Var = new s31(zv1Var.getParentActivity(), xv1Var);
                    s31Var.g(2131624061, 28, 28, "Pin", "Line");
                    s31Var.b.setText(nd6.M0(2131746919, null));
                    s31Var.c.setText(nd6.M0(2131746918, null));
                    c31Var = s31Var;
                } else {
                    c31 c31Var2 = new c31(zv1Var.getParentActivity(), xv1Var);
                    c31Var2.g(2131624061, 28, 28, "Pin", "Line");
                    c31Var2.b.setText(nd6.G(i3, "MessagesUnpinned", new Object[0]));
                    c31Var = c31Var2;
                }
                t31 t31Var = new t31(xv1Var, zv1Var.getParentActivity(), true);
                t31Var.b = d8aVar;
                t31Var.c = pt1Var;
                c31Var.setButton(t31Var);
                v31Var = v31.g(zv1Var, c31Var, 5000);
            }
            zv1Var.P3 = v31Var;
            return;
        }
        s67 s67Var = (s67) zv1Var.X4.get(Integer.valueOf(zv1Var.Z4));
        if (s67Var == null) {
            s67Var = (s67) zv1Var.G6[0].get(zv1Var.Z4);
        }
        zv1Var.Kc(s67Var);
    }

    @Override
    public final void N(String str) {
        this.b.ta(str, false);
    }

    @Override
    public final void a0(int i) {
        this.b.J(i, 0, 0, 0, true, true);
    }
}
