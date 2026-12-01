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
        aa7 aa7Var;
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
                if (!z2 && (aa7Var = chatActivityEnterView.M0) != null) {
                    aa7Var.f(!E1);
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
                be8 be8Var = new be8(hashMap, arrayList, 0, true, (ov1) eVar);
                v12 v12Var = new v12(j22Var, hashMap, arrayList);
                td8 td8Var = be8Var.a;
                td8Var.t0 = v12Var;
                td8 td8Var2 = be8Var.b;
                td8Var2.t0 = v12Var;
                td8Var.u0 = new tq3(be8Var);
                td8Var2.u0 = new uh4(be8Var, (byte) 28);
                int i4 = j22Var.W2;
                boolean z3 = j22Var.X2;
                td8Var.j0(i4, z3);
                td8Var2.j0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(be8Var);
                } else {
                    eVar.presentFragment(be8Var);
                }
                j22Var.dismiss();
                return;
            case 3:
                qtb qtbVar = (qtb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rb2 rb2Var = ((rb2[]) qtbVar.b)[i5];
                    qb2 qb2Var = (qb2) rb2Var.d;
                    if (rb2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qb2Var.a(z, true);
                }
                vja.l1 = z2;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", vja.l1);
                edit.apply();
                nr7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                z86 z86Var = (z86) obj;
                if (!z2) {
                    zpb zpbVar = z86Var.n;
                    if (zpbVar != null && zpbVar.e.h) {
                        int i6 = -z86Var.N;
                        z86Var.N = i6;
                        gl.B3(i6, zpbVar, null);
                        return;
                    }
                    zpb zpbVar2 = (zpb) view;
                    boolean z4 = zpbVar2.e.h;
                    zpbVar2.setChecked(!z4);
                    z86Var.d0(z4);
                    zpb zpbVar3 = z86Var.n;
                    if (zpbVar3 != null) {
                        if (zpbVar2.e.h) {
                            zpbVar3.setChecked(false);
                            z86Var.n.setCheckBoxIcon(2131232532);
                            z86Var.r.setVisibility(8);
                            return;
                        } else if (z86Var.e == null) {
                            zpbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                xa8 xa8Var = (xa8) obj;
                boolean z5 = !z2;
                fg7 s1 = fg7.s1(xa8Var.s2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                p31 p31Var = new p31(xa8Var.S0, xa8Var.r0);
                if (!z2) {
                    i = 2131744153;
                } else {
                    i = 2131744156;
                }
                String M0 = ve6.M0(i, null);
                if (!z2) {
                    i2 = 2131744154;
                } else {
                    i2 = 2131744157;
                }
                p31Var.I(2131623982, M0, ve6.M0(i2, null)).j();
                ra8 ra8Var = xa8Var.j1;
                if (ra8Var != null) {
                    ra8Var.a();
                    return;
                }
                return;
            default:
                ra8 ra8Var2 = (ra8) obj;
                dd6 dd6Var = dd6.N;
                if (dd6Var != null) {
                    dd6Var.D(!z2);
                }
                ra8 ra8Var3 = ra8Var2.x.j1;
                if (ra8Var3 != null) {
                    ra8Var3.a();
                    return;
                }
                return;
        }
    }
}
