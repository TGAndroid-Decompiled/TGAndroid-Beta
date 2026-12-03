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
        ua7 ua7Var;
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
                    m7Var.k(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.Y7;
                pw1 pw1Var = chatActivityEnterView.q6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (ua7Var = chatActivityEnterView.M0) != null) {
                    ua7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.p6 = !D1;
                pl.r(pw1Var);
                pl.f3(pw1Var, 500L);
                return;
            case 2:
                x22 x22Var = (x22) obj;
                e eVar = x22Var.k1;
                if (x22Var.Z1 != 0) {
                    x22Var.d3.R();
                    x22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                se8 se8Var = new se8(hashMap, arrayList, 0, true, (cw1) eVar);
                j22 j22Var = new j22(x22Var, hashMap, arrayList);
                ke8 ke8Var = se8Var.a;
                ke8Var.t0 = j22Var;
                ke8 ke8Var2 = se8Var.b;
                ke8Var2.t0 = j22Var;
                ke8Var.u0 = new oz3(se8Var, (byte) 27);
                ke8Var2.u0 = new do4(se8Var, (byte) 26);
                int i4 = x22Var.W2;
                boolean z3 = x22Var.X2;
                ke8Var.k0(i4, z3);
                ke8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(se8Var);
                } else {
                    eVar.presentFragment(se8Var);
                }
                x22Var.dismiss();
                return;
            case 3:
                kub kubVar = (kub) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    fc2 fc2Var = ((fc2[]) kubVar.b)[i5];
                    ec2 ec2Var = (ec2) fc2Var.d;
                    if (fc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ec2Var.a(z, true);
                }
                mka.k1 = z2;
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", mka.k1);
                edit.apply();
                es7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                u96 u96Var = (u96) obj;
                if (!z2) {
                    uqb uqbVar = u96Var.n;
                    if (uqbVar != null && uqbVar.e.h) {
                        int i6 = -u96Var.N;
                        u96Var.N = i6;
                        pl.C3(i6, uqbVar, null);
                        return;
                    }
                    uqb uqbVar2 = (uqb) view;
                    boolean z4 = uqbVar2.e.h;
                    uqbVar2.setChecked(!z4);
                    u96Var.e0(z4);
                    uqb uqbVar3 = u96Var.n;
                    if (uqbVar3 != null) {
                        if (uqbVar2.e.h) {
                            uqbVar3.setChecked(false);
                            u96Var.n.setCheckBoxIcon(2131232533);
                            u96Var.r.setVisibility(8);
                            return;
                        } else if (u96Var.e == null) {
                            uqbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ob8 ob8Var = (ob8) obj;
                boolean z5 = !z2;
                ah7 s1 = ah7.s1(ob8Var.w2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                c41 c41Var = new c41(ob8Var.W0, ob8Var.v0);
                if (!z2) {
                    i = 2131744144;
                } else {
                    i = 2131744147;
                }
                String M0 = qf6.M0(i, null);
                if (!z2) {
                    i2 = 2131744145;
                } else {
                    i2 = 2131744148;
                }
                c41Var.I(2131623982, M0, qf6.M0(i2, null)).j();
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    return;
                }
                return;
            default:
                ib8 ib8Var2 = (ib8) obj;
                yd6 yd6Var = yd6.N;
                if (yd6Var != null) {
                    yd6Var.D(!z2);
                }
                ib8 ib8Var3 = ib8Var2.x.n1;
                if (ib8Var3 != null) {
                    ib8Var3.a();
                    return;
                }
                return;
        }
    }
}
