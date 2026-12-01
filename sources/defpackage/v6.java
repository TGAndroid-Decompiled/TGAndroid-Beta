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
        z97 z97Var;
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
                bw1 bw1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (z97Var = chatActivityEnterView.M0) != null) {
                    z97Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.o6 = !E1;
                gl.r(bw1Var);
                gl.e3(bw1Var, 500L);
                return;
            case 2:
                j22 j22Var = (j22) obj;
                e eVar = j22Var.k1;
                if (j22Var.Z1 != 0) {
                    j22Var.d3.L();
                    j22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                yd8 yd8Var = new yd8(hashMap, arrayList, 0, true, (ov1) eVar);
                v12 v12Var = new v12(j22Var, hashMap, arrayList);
                qd8 qd8Var = yd8Var.a;
                qd8Var.t0 = v12Var;
                qd8 qd8Var2 = yd8Var.b;
                qd8Var2.t0 = v12Var;
                qd8Var.u0 = new sq3(yd8Var);
                qd8Var2.u0 = new th4(yd8Var, (byte) 28);
                int i4 = j22Var.W2;
                boolean z3 = j22Var.X2;
                qd8Var.j0(i4, z3);
                qd8Var2.j0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(yd8Var);
                } else {
                    eVar.presentFragment(yd8Var);
                }
                j22Var.dismiss();
                return;
            case 3:
                ntb ntbVar = (ntb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rb2 rb2Var = ((rb2[]) ntbVar.b)[i5];
                    qb2 qb2Var = (qb2) rb2Var.d;
                    if (rb2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qb2Var.a(z, true);
                }
                sja.l1 = z2;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", sja.l1);
                edit.apply();
                kr7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                y86 y86Var = (y86) obj;
                if (!z2) {
                    wpb wpbVar = y86Var.n;
                    if (wpbVar != null && wpbVar.e.h) {
                        int i6 = -y86Var.N;
                        y86Var.N = i6;
                        gl.B3(i6, wpbVar, null);
                        return;
                    }
                    wpb wpbVar2 = (wpb) view;
                    boolean z4 = wpbVar2.e.h;
                    wpbVar2.setChecked(!z4);
                    y86Var.d0(z4);
                    wpb wpbVar3 = y86Var.n;
                    if (wpbVar3 != null) {
                        if (wpbVar2.e.h) {
                            wpbVar3.setChecked(false);
                            y86Var.n.setCheckBoxIcon(2131232532);
                            y86Var.r.setVisibility(8);
                            return;
                        } else if (y86Var.e == null) {
                            wpbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ua8 ua8Var = (ua8) obj;
                boolean z5 = !z2;
                fg7 s1 = fg7.s1(ua8Var.s2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                p31 p31Var = new p31(ua8Var.S0, ua8Var.r0);
                if (!z2) {
                    i = 2131744153;
                } else {
                    i = 2131744156;
                }
                String M0 = ue6.M0(i, null);
                if (!z2) {
                    i2 = 2131744154;
                } else {
                    i2 = 2131744157;
                }
                p31Var.I(2131623982, M0, ue6.M0(i2, null)).j();
                oa8 oa8Var = ua8Var.j1;
                if (oa8Var != null) {
                    oa8Var.a();
                    return;
                }
                return;
            default:
                oa8 oa8Var2 = (oa8) obj;
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    cd6Var.D(!z2);
                }
                oa8 oa8Var3 = oa8Var2.x.j1;
                if (oa8Var3 != null) {
                    oa8Var3.a();
                    return;
                }
                return;
        }
    }
}
