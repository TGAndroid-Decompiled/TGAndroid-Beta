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
    public final void D(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }

    @Override
    public final void t(boolean z, boolean z2) {
        int a7;
        i31 i31Var;
        int i;
        zv1 zv1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(zv1Var.W4);
            ArrayList arrayList2 = new ArrayList(zv1Var.Y4.values());
            b41 b41Var = null;
            if (z2) {
                i = ((e) zv1Var).currentAccount;
                SharedPreferences sharedPreferences = pk7.u1(i).Z3;
                if (zv1Var.W4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + zv1Var.m6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + zv1Var.m6, ((Integer) zv1Var.W4.get(0)).intValue()).commit();
                }
                zv1Var.ld(0, true);
            } else {
                zv1Var.getNotificationCenter().k(xw7.v0, Long.valueOf(zv1Var.m6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            b41 b41Var2 = zv1Var.Q3;
            if (b41Var2 != null) {
                b41Var2.b();
            }
            zv1Var.R3 = true;
            int i2 = zv1Var.S3 + 1;
            zv1Var.S3 = i2;
            boolean z3 = zv1Var.y4;
            zv1 zv1Var2 = this.a;
            if (z3) {
                a7 = zv1Var2.a7();
            } else {
                a7 = zv1Var.a7();
            }
            int i3 = a7;
            if (!zv1Var.y4) {
                zv1Var2 = zv1Var;
            }
            ArrayList arrayList3 = new ArrayList(zv1Var2.W4);
            kga kgaVar = new kga(this, z2, arrayList, arrayList2, i3, i2);
            pt1 pt1Var = new pt1(this, z2, arrayList3, i2);
            xv1 xv1Var = zv1Var.Ia;
            if (zv1Var.getParentActivity() == null) {
                pt1Var.run();
            } else {
                if (z2) {
                    y31 y31Var = new y31(zv1Var.getParentActivity(), xv1Var);
                    y31Var.g(2131624063, 28, 28, "Pin", "Line");
                    y31Var.b.setText(wi6.M0(2131746816, null));
                    y31Var.c.setText(wi6.M0(2131746815, null));
                    i31Var = y31Var;
                } else {
                    i31 i31Var2 = new i31(zv1Var.getParentActivity(), xv1Var);
                    i31Var2.g(2131624063, 28, 28, "Pin", "Line");
                    i31Var2.b.setText(wi6.G(i3, "MessagesUnpinned", new Object[0]));
                    i31Var = i31Var2;
                }
                z31 z31Var = new z31(xv1Var, zv1Var.getParentActivity(), true);
                z31Var.b = kgaVar;
                z31Var.c = pt1Var;
                i31Var.setButton(z31Var);
                b41Var = b41.g(zv1Var, i31Var, 5000);
            }
            zv1Var.Q3 = b41Var;
            return;
        }
        fc7 fc7Var = (fc7) zv1Var.Y4.get(Integer.valueOf(zv1Var.a5));
        if (fc7Var == null) {
            fc7Var = (fc7) zv1Var.H6[0].get(zv1Var.a5);
        }
        zv1Var.Mc(fc7Var);
    }

    @Override
    public final void x(String str) {
        this.b.ra(str, false);
    }
}
