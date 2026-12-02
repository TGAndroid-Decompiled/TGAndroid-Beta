package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class et1 implements yt1 {
    public final ov1 a;
    public final ov1 b;

    public et1(ov1 ov1Var, ov1 ov1Var2) {
        this.b = ov1Var;
        this.a = ov1Var2;
    }

    @Override
    public final void b(boolean z, boolean z2) {
        int b7;
        o21 o21Var;
        int i;
        ov1 ov1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(ov1Var.V4);
            ArrayList arrayList2 = new ArrayList(ov1Var.X4.values());
            h31 h31Var = null;
            if (z2) {
                i = ((e) ov1Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i).X3;
                if (ov1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + ov1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + ov1Var.l6, ((Integer) ov1Var.V4.get(0)).intValue()).commit();
                }
                ov1Var.fd(0, true);
            } else {
                ov1Var.getNotificationCenter().k(or7.t0, Long.valueOf(ov1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            h31 h31Var2 = ov1Var.P3;
            if (h31Var2 != null) {
                h31Var2.b();
            }
            ov1Var.Q3 = true;
            int i2 = ov1Var.R3 + 1;
            ov1Var.R3 = i2;
            boolean z3 = ov1Var.x4;
            ov1 ov1Var2 = this.a;
            if (z3) {
                b7 = ov1Var2.b7();
            } else {
                b7 = ov1Var.b7();
            }
            int i3 = b7;
            if (!ov1Var.x4) {
                ov1Var2 = ov1Var;
            }
            ArrayList arrayList3 = new ArrayList(ov1Var2.V4);
            haa haaVar = new haa(this, z2, arrayList, arrayList2, i3, i2);
            dt1 dt1Var = new dt1(this, z2, arrayList3, i2);
            mv1 mv1Var = ov1Var.Da;
            if (ov1Var.getParentActivity() == null) {
                dt1Var.run();
            } else {
                if (z2) {
                    e31 e31Var = new e31(ov1Var.getParentActivity(), mv1Var);
                    e31Var.g(2131624061, 28, 28, "Pin", "Line");
                    e31Var.b.setText(ue6.M0(2131746938, null));
                    e31Var.c.setText(ue6.M0(2131746937, null));
                    o21Var = e31Var;
                } else {
                    o21 o21Var2 = new o21(ov1Var.getParentActivity(), mv1Var);
                    o21Var2.g(2131624061, 28, 28, "Pin", "Line");
                    o21Var2.b.setText(ue6.G(i3, "MessagesUnpinned", new Object[0]));
                    o21Var = o21Var2;
                }
                f31 f31Var = new f31(mv1Var, ov1Var.getParentActivity(), true);
                f31Var.b = haaVar;
                f31Var.c = dt1Var;
                o21Var.setButton(f31Var);
                h31Var = h31.g(ov1Var, o21Var, 5000);
            }
            ov1Var.P3 = h31Var;
            return;
        }
        z77 z77Var = (z77) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4));
        if (z77Var == null) {
            z77Var = (z77) ov1Var.G6[0].get(ov1Var.Z4);
        }
        ov1Var.Ic(z77Var);
    }

    @Override
    public final void h(String str) {
        this.b.sa(str, false);
    }

    @Override
    public final void m(int i) {
        this.b.K(i, 0, 0, 0, true, true);
    }
}
