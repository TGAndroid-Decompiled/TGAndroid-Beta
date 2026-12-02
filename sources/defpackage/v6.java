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
        ta7 ta7Var;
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
                ow1 ow1Var = chatActivityEnterView.q6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (ta7Var = chatActivityEnterView.M0) != null) {
                    ta7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.p6 = !E1;
                ol.r(ow1Var);
                ol.e3(ow1Var, 500L);
                return;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.k1;
                if (w22Var.Z1 != 0) {
                    w22Var.d3.R();
                    w22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                se8 se8Var = new se8(hashMap, arrayList, 0, true, (bw1) eVar);
                i22 i22Var = new i22(w22Var, hashMap, arrayList);
                ke8 ke8Var = se8Var.a;
                ke8Var.t0 = i22Var;
                ke8 ke8Var2 = se8Var.b;
                ke8Var2.t0 = i22Var;
                ke8Var.u0 = new nz3(se8Var, (byte) 27);
                ke8Var2.u0 = new co4(se8Var, (byte) 26);
                int i4 = w22Var.W2;
                boolean z3 = w22Var.X2;
                ke8Var.k0(i4, z3);
                ke8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(se8Var);
                } else {
                    eVar.presentFragment(se8Var);
                }
                w22Var.dismiss();
                return;
            case 3:
                lub lubVar = (lub) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    ec2 ec2Var = ((ec2[]) lubVar.b)[i5];
                    dc2 dc2Var = (dc2) ec2Var.d;
                    if (ec2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dc2Var.a(z, true);
                }
                mka.k1 = z2;
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", mka.k1);
                edit.apply();
                es7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                t96 t96Var = (t96) obj;
                if (!z2) {
                    uqb uqbVar = t96Var.n;
                    if (uqbVar != null && uqbVar.e.h) {
                        int i6 = -t96Var.N;
                        t96Var.N = i6;
                        ol.B3(i6, uqbVar, null);
                        return;
                    }
                    uqb uqbVar2 = (uqb) view;
                    boolean z4 = uqbVar2.e.h;
                    uqbVar2.setChecked(!z4);
                    t96Var.e0(z4);
                    uqb uqbVar3 = t96Var.n;
                    if (uqbVar3 != null) {
                        if (uqbVar2.e.h) {
                            uqbVar3.setChecked(false);
                            t96Var.n.setCheckBoxIcon(2131232533);
                            t96Var.r.setVisibility(8);
                            return;
                        } else if (t96Var.e == null) {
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
                zg7 s1 = zg7.s1(ob8Var.w2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                b41 b41Var = new b41(ob8Var.W0, ob8Var.v0);
                if (!z2) {
                    i = 2131744147;
                } else {
                    i = 2131744150;
                }
                String M0 = pf6.M0(i, null);
                if (!z2) {
                    i2 = 2131744148;
                } else {
                    i2 = 2131744151;
                }
                b41Var.I(2131623982, M0, pf6.M0(i2, null)).j();
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    return;
                }
                return;
            default:
                ib8 ib8Var2 = (ib8) obj;
                xd6 xd6Var = xd6.N;
                if (xd6Var != null) {
                    xd6Var.D(!z2);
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
