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
        r87 r87Var;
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
                    m7Var.j(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.f8;
                ow1 ow1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean G1 = chatActivityEnterView.G1();
                if (!z2 && (r87Var = chatActivityEnterView.M0) != null) {
                    r87Var.f(!G1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.o6 = !G1;
                hm.r(ow1Var);
                hm.d3(ow1Var, 500L);
                return;
            case 2:
                o22 o22Var = (o22) obj;
                e eVar = o22Var.Z1;
                if (o22Var.N2 != 0) {
                    o22Var.W3.f0();
                    o22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ac8 ac8Var = new ac8(hashMap, arrayList, 0, true, (zv1) eVar);
                d22 d22Var = new d22(o22Var, hashMap, arrayList);
                sb8 sb8Var = ac8Var.a;
                sb8Var.t0 = d22Var;
                sb8 sb8Var2 = ac8Var.b;
                sb8Var2.t0 = d22Var;
                sb8Var.u0 = new ci4(ac8Var, (byte) 24);
                sb8Var2.u0 = new dj4(ac8Var, (byte) 26);
                int i4 = o22Var.P3;
                boolean z3 = o22Var.Q3;
                sb8Var.k0(i4, z3);
                sb8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(ac8Var);
                } else {
                    eVar.presentFragment(ac8Var);
                }
                o22Var.dismiss();
                return;
            case 3:
                qrb qrbVar = (qrb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    tb2 tb2Var = ((tb2[]) qrbVar.b)[i5];
                    sb2 sb2Var = (sb2) tb2Var.d;
                    if (tb2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2Var.a(z, true);
                }
                rha.l1 = z2;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("useThreeLinesLayout", rha.l1);
                edit.apply();
                op7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                t76 t76Var = (t76) obj;
                if (!z2) {
                    xnb xnbVar = t76Var.n;
                    if (xnbVar != null && xnbVar.e.h) {
                        int i6 = -t76Var.N;
                        t76Var.N = i6;
                        hm.A3(i6, xnbVar, null);
                        return;
                    }
                    xnb xnbVar2 = (xnb) view;
                    boolean z4 = xnbVar2.e.h;
                    xnbVar2.setChecked(!z4);
                    t76Var.e0(z4);
                    xnb xnbVar3 = t76Var.n;
                    if (xnbVar3 != null) {
                        if (xnbVar2.e.h) {
                            xnbVar3.setChecked(false);
                            t76Var.n.setCheckBoxIcon(2131232530);
                            t76Var.r.setVisibility(8);
                            return;
                        } else if (t76Var.e == null) {
                            xnbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                x88 x88Var = (x88) obj;
                boolean z5 = !z2;
                ye7 t1 = ye7.t1(x88Var.s2);
                if (t1.R3 != z5) {
                    SharedPreferences.Editor edit2 = t1.Y3.edit();
                    t1.R3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    t1.getNotificationCenter().k(211, new Object[0]);
                }
                d41 d41Var = new d41(x88Var.S0, x88Var.r0);
                if (!z2) {
                    i = 2131744129;
                } else {
                    i = 2131744132;
                }
                String M0 = nd6.M0(i, null);
                if (!z2) {
                    i2 = 2131744130;
                } else {
                    i2 = 2131744133;
                }
                d41Var.I(2131623982, M0, nd6.M0(i2, null)).j();
                r88 r88Var = x88Var.j1;
                if (r88Var != null) {
                    r88Var.a();
                    return;
                }
                return;
            default:
                r88 r88Var2 = (r88) obj;
                wb6 wb6Var = wb6.N;
                if (wb6Var != null) {
                    wb6Var.D(!z2);
                }
                r88 r88Var3 = r88Var2.x.j1;
                if (r88Var3 != null) {
                    r88Var3.a();
                    return;
                }
                return;
        }
    }
}
