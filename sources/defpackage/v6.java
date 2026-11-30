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
        x77 x77Var;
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
                    m7Var.g(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.X7;
                pv1 pv1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (x77Var = chatActivityEnterView.M0) != null) {
                    x77Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.o6 = !E1;
                gl.r(pv1Var);
                gl.e3(pv1Var, 500L);
                return;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.Z1;
                if (s12Var.N2 != 0) {
                    s12Var.W3.R();
                    s12Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                rb8 rb8Var = new rb8(hashMap, arrayList, 0, true, (cv1) eVar);
                h12 h12Var = new h12(s12Var, hashMap, arrayList);
                jb8 jb8Var = rb8Var.a;
                jb8Var.t0 = h12Var;
                jb8 jb8Var2 = rb8Var.b;
                jb8Var2.t0 = h12Var;
                jb8Var.u0 = new e44(rb8Var, (byte) 23);
                jb8Var2.u0 = new hk4(rb8Var, (byte) 26);
                int i4 = s12Var.P3;
                boolean z3 = s12Var.Q3;
                jb8Var.i0(i4, z3);
                jb8Var2.i0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(rb8Var);
                } else {
                    eVar.presentFragment(rb8Var);
                }
                s12Var.dismiss();
                return;
            case 3:
                drb drbVar = (drb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    wa2 wa2Var = ((wa2[]) drbVar.b)[i5];
                    va2 va2Var = (va2) wa2Var.d;
                    if (wa2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    va2Var.a(z, true);
                }
                kha.l1 = z2;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", kha.l1);
                edit.apply();
                ep7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                y66 y66Var = (y66) obj;
                if (!z2) {
                    lnb lnbVar = y66Var.n;
                    if (lnbVar != null && lnbVar.e.h) {
                        int i6 = -y66Var.N;
                        y66Var.N = i6;
                        gl.B3(i6, lnbVar, null);
                        return;
                    }
                    lnb lnbVar2 = (lnb) view;
                    boolean z4 = lnbVar2.e.h;
                    lnbVar2.setChecked(!z4);
                    y66Var.c0(z4);
                    lnb lnbVar3 = y66Var.n;
                    if (lnbVar3 != null) {
                        if (lnbVar2.e.h) {
                            lnbVar3.setChecked(false);
                            y66Var.n.setCheckBoxIcon(2131232532);
                            y66Var.r.setVisibility(8);
                            return;
                        } else if (y66Var.e == null) {
                            lnbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                m88 m88Var = (m88) obj;
                boolean z5 = !z2;
                ce7 s1 = ce7.s1(m88Var.m2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(212, new Object[0]);
                }
                e31 e31Var = new e31(m88Var.M0, m88Var.l0);
                if (!z2) {
                    i = 2131744153;
                } else {
                    i = 2131744156;
                }
                String M0 = sc6.M0(i, null);
                if (!z2) {
                    i2 = 2131744154;
                } else {
                    i2 = 2131744157;
                }
                e31Var.I(2131623982, M0, sc6.M0(i2, null)).j();
                h88 h88Var = m88Var.d1;
                if (h88Var != null) {
                    h88Var.a();
                    return;
                }
                return;
            default:
                h88 h88Var2 = (h88) obj;
                ab6 ab6Var = ab6.N;
                if (ab6Var != null) {
                    ab6Var.D(!z2);
                }
                h88 h88Var3 = h88Var2.x.d1;
                if (h88Var3 != null) {
                    h88Var3.a();
                    return;
                }
                return;
        }
    }
}
