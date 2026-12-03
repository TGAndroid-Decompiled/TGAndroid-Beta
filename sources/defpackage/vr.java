package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vr implements ac9 {
    public final byte a;
    public final as7 b;
    public final Object c;
    public final Object d;

    public vr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (as7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        p8a p8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        as7 as7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                bs bsVar = (bs) as7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                as asVar = (as) view;
                e66 e66Var = (e66) bsVar.f3.get(i);
                if (e66Var.e && !ygc.n()) {
                    eVar.showDialog(new dq8(eVar, 10, true));
                    return;
                } else if (!rye.a(e66Var)) {
                    x86 x86Var = new x86(context);
                    x86Var.a = i;
                    bsVar.g3.v0(x86Var);
                    rye.b(e66Var);
                    int i3 = as.h;
                    asVar.b(true, true);
                    for (int i4 = 0; i4 < bsVar.getChildCount(); i4++) {
                        as asVar2 = (as) bsVar.getChildAt(i4);
                        if (asVar2 != asVar) {
                            asVar2.b(false, true);
                        }
                    }
                    es7.e().k(296, 5, e66Var);
                    return;
                } else {
                    return;
                }
            case 1:
                l05 l05Var = (l05) as7Var;
                LinkedHashMap linkedHashMap = l05Var.V1;
                j05 j05Var = (j05) obj;
                h05 h05Var = (h05) obj2;
                cy0 cy0Var = l05Var.c;
                cec G = l05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        rj.l(l05Var.getContext(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), null, new b05(l05Var, (byte) 2), new a05(l05Var, (byte) 3), false, false, l05Var.H0).W0();
                        return;
                    } else if (j05Var != null) {
                        if (G.I(i05.class)) {
                            l05Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            l05Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            l05Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (h05Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                mc9 mc9Var = l05Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    l05Var.Q1.getClass();
                                    if (size >= 10) {
                                        new c41(cy0Var, l05Var.H0).Q(2131623982, 36, qf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            cy0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < l05Var.e2.E.size(); i5++) {
                                    cec G2 = l05Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < mc9Var.getChildCount(); i6++) {
                                    View childAt = mc9Var.getChildAt(i6);
                                    if ((childAt instanceof p8a) && (user = (p8aVar = (p8a) childAt).getUser()) != null && user.id == user2.id) {
                                        p8aVar.c(containsKey, true);
                                    }
                                }
                                b61 b61Var = l05Var.W1;
                                if (b61Var != null) {
                                    b61Var.c(linkedHashMap.size(), true);
                                    b61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            pl.v1(l05Var.l2);
                            if (l05Var.O1) {
                                r4b r4bVar = new r4b(l05Var.getContext(), l05Var.H0, user3, new a05(l05Var, (byte) 1));
                                if (!pl.Q1()) {
                                    r4bVar.U(l05Var.f1);
                                }
                                r4bVar.show();
                                return;
                            } else if (mhc.b(user3.id)) {
                                a10.v(qf6.a0(null, null, 2131743380, vh3.s(user3.id)), new c41(cy0Var, l05Var.H0), 2131624012, 36);
                                return;
                            } else {
                                i15 i15Var = new i15(l05Var.getContext(), l05Var.a, user3.id, mo0.d(mo0.c(1, l05Var.d2)), new b05(l05Var, (byte) 0));
                                long j = user3.id;
                                mk0 mk0Var = l05Var.P1;
                                if (mk0Var != null && mk0Var.a(j)) {
                                    z = true;
                                }
                                i15Var.V0(z);
                                i15Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                ba8 ba8Var = (ba8) as7Var;
                jd6 jd6Var = (jd6) view;
                od6 od6Var = jd6Var.L;
                dy5 I = dy5.I((whb) obj, new x73(), view);
                I.p(15, -1, qf6.a0(null, null, 2131748551, qf6.x(od6Var.d, true)));
                I.k();
                I.b(2131232274, qf6.M0(2131747500, null), new y96((hib) obj2, od6Var, (byte) 5), false);
                I.l(2131232111, qf6.M0(2131751724, null), new y96(ba8Var, jd6Var, (byte) 6), !od6Var.e);
                I.l(2131232116, qf6.M0(2131751555, null), new y96(ba8Var, od6Var, (byte) 7), (ba8Var.N == ygc.h(ba8Var.O).e() || ba8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((k09) as7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                c7a c7aVar = (c7a) as7Var;
                qic qicVar = (qic) obj;
                x73 x73Var = (x73) obj2;
                if (view instanceof kka) {
                    u87 message = ((kka) view).getMessage();
                    if (message != null) {
                        ns3.q(c7aVar.a).v(c7aVar);
                        if (c7aVar.X1 != null) {
                            qe4.H(c7aVar.a).g(c7aVar.X1.F0());
                            c7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                c7aVar.X1 = message;
                                ns3.q(c7aVar.a).a(T0, message, c7aVar);
                                qe4.H(c7aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        c7aVar.W1.a(message);
                        c7a c7aVar2 = c7aVar.R1;
                        if (c7aVar2 != null) {
                            c7aVar2.dismiss();
                        }
                        c7aVar.dismiss();
                        return;
                    }
                    return;
                }
                cec G3 = c7aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new c7a(c7aVar.getContext(), true, c7aVar, qicVar, x73Var).show();
                        return;
                    } else if (i7 == 2) {
                        c7aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        c7aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        c7aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                meb mebVar = (meb) as7Var;
                Context context2 = (Context) obj2;
                dhb dhbVar = (dhb) obj;
                cw3 cw3Var = mebVar.Q1;
                cw3 cw3Var2 = mebVar.P1;
                cec G4 = mebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(keb.class) && (webPage = mebVar.X1) != null && !meb.W0(webPage)) {
                        feb febVar = new feb(context2, mebVar.a);
                        fa6 fa6Var = new fa6();
                        fa6Var.c = cw3Var2.d.getText().toString();
                        if (mebVar.d2) {
                            str = cw3Var.d.getText().toString();
                        }
                        fa6Var.b = str;
                        TLRPC.WebPage webPage2 = mebVar.X1;
                        fa6Var.d = webPage2;
                        fa6Var.e = mebVar.f2;
                        fa6Var.f = mebVar.e2;
                        bn9 bn9Var = new bn9(mebVar, (byte) 16);
                        febVar.H = fa6Var;
                        if (webPage2 != null && (webPage2.photo != null || u87.K4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        v97 v97Var = febVar.y;
                        v97Var.setVisibility(i2);
                        febVar.f.b(febVar.a, fa6Var, false);
                        febVar.x.a(!fa6Var.f, false);
                        v97Var.a(!fa6Var.e, false);
                        febVar.I = bn9Var;
                        febVar.e.setImageDrawable(new fk5(dhbVar, (byte) 6));
                        febVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof uqb)) {
                        boolean z3 = !mebVar.d2;
                        mebVar.d2 = z3;
                        ((uqb) view).setChecked(z3);
                        mebVar.O1.O(true);
                        if (mebVar.d2) {
                            cw3Var.requestFocus();
                            return;
                        } else {
                            cw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public vr(as7 as7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = context;
        this.c = obj;
    }
}
