package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public v6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        z87 z87Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z2) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        r7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var = r7Var.Q;
                if (m7Var != null) {
                    m7Var.m(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.X7;
                pv1 pv1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (z87Var = chatActivityEnterView.M0) != null) {
                    z87Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.o6 = !E1;
                hl.r(pv1Var);
                hl.e3(pv1Var, 500L);
                return;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.Z1;
                if (s12Var.N2 != 0) {
                    s12Var.W3.f0();
                    s12Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                yc8 yc8Var = new yc8(hashMap, arrayList, 0, true, (cv1) eVar);
                h12 h12Var = new h12(s12Var, hashMap, arrayList);
                qc8 qc8Var = yc8Var.a;
                qc8Var.t0 = h12Var;
                qc8 qc8Var2 = yc8Var.b;
                qc8Var2.t0 = h12Var;
                qc8Var.u0 = new zh4(yc8Var, (byte) 24);
                qc8Var2.u0 = new bj4(yc8Var, (byte) 26);
                int i4 = s12Var.P3;
                boolean z3 = s12Var.Q3;
                qc8Var.j0(i4, z3);
                qc8Var2.j0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(yc8Var);
                } else {
                    eVar.presentFragment(yc8Var);
                }
                s12Var.dismiss();
                return;
            case 3:
                lsb lsbVar = (lsb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    xa2 xa2Var = ((xa2[]) lsbVar.b)[i5];
                    wa2 wa2Var = (wa2) xa2Var.d;
                    if (xa2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wa2Var.a(z, true);
                }
                qia.l1 = z2;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", qia.l1);
                edit.apply();
                lq7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                c86 c86Var = (c86) obj;
                if (!z2) {
                    tob tobVar = c86Var.n;
                    if (tobVar != null && tobVar.e.h) {
                        int i6 = -c86Var.N;
                        c86Var.N = i6;
                        hl.B3(i6, tobVar, null);
                        return;
                    }
                    tob tobVar2 = (tob) view;
                    boolean z4 = tobVar2.e.h;
                    tobVar2.setChecked(!z4);
                    c86Var.d0(z4);
                    tob tobVar3 = c86Var.n;
                    if (tobVar3 != null) {
                        if (tobVar2.e.h) {
                            tobVar3.setChecked(false);
                            c86Var.n.setCheckBoxIcon(2131232532);
                            c86Var.r.setVisibility(8);
                            return;
                        } else if (c86Var.e == null) {
                            tobVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                t98 t98Var = (t98) obj;
                boolean z5 = !z2;
                ef7 s1 = ef7.s1(t98Var.s2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                e31 e31Var = new e31(t98Var.S0, t98Var.r0);
                if (!z2) {
                    i = 2131744153;
                } else {
                    i = 2131744156;
                }
                String M0 = xd6.M0(i, null);
                if (!z2) {
                    i2 = 2131744154;
                } else {
                    i2 = 2131744157;
                }
                e31Var.I(2131623982, M0, xd6.M0(i2, null)).j();
                o98 o98Var = t98Var.j1;
                if (o98Var != null) {
                    o98Var.a();
                    return;
                }
                return;
            default:
                o98 o98Var2 = (o98) obj;
                fc6 fc6Var = fc6.N;
                if (fc6Var != null) {
                    fc6Var.D(!z2);
                }
                o98 o98Var3 = o98Var2.x.j1;
                if (o98Var3 != null) {
                    o98Var3.a();
                    return;
                }
                return;
        }
    }
}
