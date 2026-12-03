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
        sa7 sa7Var;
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
                if (!z2 && (sa7Var = chatActivityEnterView.M0) != null) {
                    sa7Var.f(!E1);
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
                re8 re8Var = new re8(hashMap, arrayList, 0, true, (bw1) eVar);
                i22 i22Var = new i22(w22Var, hashMap, arrayList);
                je8 je8Var = re8Var.a;
                je8Var.t0 = i22Var;
                je8 je8Var2 = re8Var.b;
                je8Var2.t0 = i22Var;
                je8Var.u0 = new nz3(re8Var, (byte) 27);
                je8Var2.u0 = new bo4(re8Var, (byte) 26);
                int i4 = w22Var.W2;
                boolean z3 = w22Var.X2;
                je8Var.k0(i4, z3);
                je8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(re8Var);
                } else {
                    eVar.presentFragment(re8Var);
                }
                w22Var.dismiss();
                return;
            case 3:
                kub kubVar = (kub) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    ec2 ec2Var = ((ec2[]) kubVar.b)[i5];
                    dc2 dc2Var = (dc2) ec2Var.d;
                    if (ec2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dc2Var.a(z, true);
                }
                lka.k1 = z2;
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", lka.k1);
                edit.apply();
                ds7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                s96 s96Var = (s96) obj;
                if (!z2) {
                    tqb tqbVar = s96Var.n;
                    if (tqbVar != null && tqbVar.e.h) {
                        int i6 = -s96Var.N;
                        s96Var.N = i6;
                        ol.B3(i6, tqbVar, null);
                        return;
                    }
                    tqb tqbVar2 = (tqb) view;
                    boolean z4 = tqbVar2.e.h;
                    tqbVar2.setChecked(!z4);
                    s96Var.e0(z4);
                    tqb tqbVar3 = s96Var.n;
                    if (tqbVar3 != null) {
                        if (tqbVar2.e.h) {
                            tqbVar3.setChecked(false);
                            s96Var.n.setCheckBoxIcon(2131232533);
                            s96Var.r.setVisibility(8);
                            return;
                        } else if (s96Var.e == null) {
                            tqbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                nb8 nb8Var = (nb8) obj;
                boolean z5 = !z2;
                yg7 s1 = yg7.s1(nb8Var.w2);
                if (s1.R3 != z5) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(211, new Object[0]);
                }
                b41 b41Var = new b41(nb8Var.W0, nb8Var.v0);
                if (!z2) {
                    i = 2131744147;
                } else {
                    i = 2131744150;
                }
                String M0 = of6.M0(i, null);
                if (!z2) {
                    i2 = 2131744148;
                } else {
                    i2 = 2131744151;
                }
                b41Var.I(2131623982, M0, of6.M0(i2, null)).j();
                hb8 hb8Var = nb8Var.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                    return;
                }
                return;
            default:
                hb8 hb8Var2 = (hb8) obj;
                wd6 wd6Var = wd6.N;
                if (wd6Var != null) {
                    wd6Var.D(!z2);
                }
                hb8 hb8Var3 = hb8Var2.x.n1;
                if (hb8Var3 != null) {
                    hb8Var3.a();
                    return;
                }
                return;
        }
    }
}
