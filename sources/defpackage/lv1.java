package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lv1 implements fw1 {
    public final wx1 a;
    public final wx1 b;

    public lv1(wx1 wx1Var, wx1 wx1Var2) {
        this.b = wx1Var;
        this.a = wx1Var2;
    }

    @Override
    public final void A(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }

    @Override
    public final void m(boolean z, boolean z2) {
        int i7;
        b51 b51Var;
        int i;
        wx1 wx1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(wx1Var.Z4);
            ArrayList arrayList2 = new ArrayList(wx1Var.b5.values());
            u51 u51Var = null;
            if (z2) {
                i = ((e) wx1Var).currentAccount;
                SharedPreferences sharedPreferences = cq7.w1(i).c4;
                if (wx1Var.Z4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + wx1Var.p6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + wx1Var.p6, ((Integer) wx1Var.Z4.get(0)).intValue()).commit();
                }
                wx1Var.vd(0, true);
            } else {
                wx1Var.getNotificationCenter().k(v28.v0, Long.valueOf(wx1Var.p6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            u51 u51Var2 = wx1Var.T3;
            if (u51Var2 != null) {
                u51Var2.b();
            }
            wx1Var.U3 = true;
            int i2 = wx1Var.V3 + 1;
            wx1Var.V3 = i2;
            boolean z3 = wx1Var.B4;
            wx1 wx1Var2 = this.a;
            if (z3) {
                i7 = wx1Var2.i7();
            } else {
                i7 = wx1Var.i7();
            }
            int i3 = i7;
            if (!wx1Var.B4) {
                wx1Var2 = wx1Var;
            }
            ArrayList arrayList3 = new ArrayList(wx1Var2.Z4);
            ana anaVar = new ana(this, z2, arrayList, arrayList2, i3, i2);
            kv1 kv1Var = new kv1(this, z2, arrayList3, i2);
            ux1 ux1Var = wx1Var.Ma;
            if (wx1Var.getParentActivity() == null) {
                kv1Var.run();
            } else {
                if (z2) {
                    r51 r51Var = new r51(wx1Var.getParentActivity(), ux1Var);
                    r51Var.g(2131624077, 28, 28, "Pin", "Line");
                    r51Var.b.setText(uo6.M0(2131746788, null));
                    r51Var.c.setText(uo6.M0(2131746787, null));
                    b51Var = r51Var;
                } else {
                    b51 b51Var2 = new b51(wx1Var.getParentActivity(), ux1Var);
                    b51Var2.g(2131624077, 28, 28, "Pin", "Line");
                    b51Var2.b.setText(uo6.G(i3, "MessagesUnpinned", new Object[0]));
                    b51Var = b51Var2;
                }
                s51 s51Var = new s51(ux1Var, wx1Var.getParentActivity(), true);
                s51Var.b = anaVar;
                s51Var.c = kv1Var;
                b51Var.setButton(s51Var);
                u51Var = u51.g(wx1Var, b51Var, 5000);
            }
            wx1Var.T3 = u51Var;
            return;
        }
        qh7 qh7Var = (qh7) wx1Var.b5.get(Integer.valueOf(wx1Var.d5));
        if (qh7Var == null) {
            qh7Var = (qh7) wx1Var.K6[0].get(wx1Var.d5);
        }
        wx1Var.Wc(qh7Var);
    }

    @Override
    public final void u(String str) {
        this.b.Aa(str, false);
    }
}
