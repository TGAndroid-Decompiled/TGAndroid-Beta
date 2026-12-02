package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ur implements ac9 {
    public final byte a;
    public final as7 b;
    public final Object c;
    public final Object d;

    public ur(Object obj, Object obj2, Object obj3, byte b) {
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
                as asVar = (as) as7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zr zrVar = (zr) view;
                d66 d66Var = (d66) asVar.f3.get(i);
                if (d66Var.e && !ygc.n()) {
                    eVar.showDialog(new dq8(eVar, 10, true));
                    return;
                } else if (!sye.a(d66Var)) {
                    w86 w86Var = new w86(context);
                    w86Var.a = i;
                    asVar.g3.v0(w86Var);
                    sye.b(d66Var);
                    int i3 = zr.h;
                    zrVar.b(true, true);
                    for (int i4 = 0; i4 < asVar.getChildCount(); i4++) {
                        zr zrVar2 = (zr) asVar.getChildAt(i4);
                        if (zrVar2 != zrVar) {
                            zrVar2.b(false, true);
                        }
                    }
                    es7.e().k(296, 5, d66Var);
                    return;
                } else {
                    return;
                }
            case 1:
                k05 k05Var = (k05) as7Var;
                LinkedHashMap linkedHashMap = k05Var.V1;
                i05 i05Var = (i05) obj;
                g05 g05Var = (g05) obj2;
                by0 by0Var = k05Var.c;
                cec G = k05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        qj.l(k05Var.getContext(), pf6.M0(2131751195, null), pf6.M0(2131751200, null), null, new a05(k05Var, (byte) 2), new zz4(k05Var, (byte) 3), false, false, k05Var.H0).W0();
                        return;
                    } else if (i05Var != null) {
                        if (G.I(h05.class)) {
                            k05Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            k05Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            k05Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (g05Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                mc9 mc9Var = k05Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    k05Var.Q1.getClass();
                                    if (size >= 10) {
                                        new b41(by0Var, k05Var.H0).Q(2131623982, 36, pf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            by0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < k05Var.e2.E.size(); i5++) {
                                    cec G2 = k05Var.e2.G(i5);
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
                                a61 a61Var = k05Var.W1;
                                if (a61Var != null) {
                                    a61Var.c(linkedHashMap.size(), true);
                                    a61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            ol.u1(k05Var.l2);
                            if (k05Var.O1) {
                                r4b r4bVar = new r4b(k05Var.getContext(), k05Var.H0, user3, new zz4(k05Var, (byte) 1));
                                if (!ol.P1()) {
                                    r4bVar.U(k05Var.f1);
                                }
                                r4bVar.show();
                                return;
                            } else if (mhc.b(user3.id)) {
                                z00.v(pf6.a0(null, null, 2131743383, uh3.s(user3.id)), new b41(by0Var, k05Var.H0), 2131624012, 36);
                                return;
                            } else {
                                h15 h15Var = new h15(k05Var.getContext(), k05Var.a, user3.id, lo0.d(lo0.c(1, k05Var.d2)), new a05(k05Var, (byte) 0));
                                long j = user3.id;
                                lk0 lk0Var = k05Var.P1;
                                if (lk0Var != null && lk0Var.a(j)) {
                                    z = true;
                                }
                                h15Var.V0(z);
                                h15Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                ba8 ba8Var = (ba8) as7Var;
                id6 id6Var = (id6) view;
                nd6 nd6Var = id6Var.L;
                cy5 I = cy5.I((whb) obj, new w73(), view);
                I.p(15, -1, pf6.a0(null, null, 2131748551, pf6.x(nd6Var.d, true)));
                I.k();
                I.b(2131232274, pf6.M0(2131747500, null), new x96((hib) obj2, nd6Var, (byte) 5), false);
                I.l(2131232111, pf6.M0(2131751724, null), new x96(ba8Var, id6Var, (byte) 6), !nd6Var.e);
                I.l(2131232116, pf6.M0(2131751555, null), new x96(ba8Var, nd6Var, (byte) 7), (ba8Var.N == ygc.h(ba8Var.O).e() || ba8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((j09) as7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                c7a c7aVar = (c7a) as7Var;
                qic qicVar = (qic) obj;
                w73 w73Var = (w73) obj2;
                if (view instanceof kka) {
                    t87 message = ((kka) view).getMessage();
                    if (message != null) {
                        ms3.q(c7aVar.a).v(c7aVar);
                        if (c7aVar.X1 != null) {
                            qe4.H(c7aVar.a).g(c7aVar.X1.F0());
                            c7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                c7aVar.X1 = message;
                                ms3.q(c7aVar.a).a(S0, message, c7aVar);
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
                        new c7a(c7aVar.getContext(), true, c7aVar, qicVar, w73Var).show();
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
                bw3 bw3Var = mebVar.Q1;
                bw3 bw3Var2 = mebVar.P1;
                cec G4 = mebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(keb.class) && (webPage = mebVar.X1) != null && !meb.W0(webPage)) {
                        feb febVar = new feb(context2, mebVar.a);
                        ea6 ea6Var = new ea6();
                        ea6Var.c = bw3Var2.d.getText().toString();
                        if (mebVar.d2) {
                            str = bw3Var.d.getText().toString();
                        }
                        ea6Var.b = str;
                        TLRPC.WebPage webPage2 = mebVar.X1;
                        ea6Var.d = webPage2;
                        ea6Var.e = mebVar.f2;
                        ea6Var.f = mebVar.e2;
                        bn9 bn9Var = new bn9(mebVar, (byte) 16);
                        febVar.H = ea6Var;
                        if (webPage2 != null && (webPage2.photo != null || t87.J4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        u97 u97Var = febVar.y;
                        u97Var.setVisibility(i2);
                        febVar.f.b(febVar.a, ea6Var, false);
                        febVar.x.a(!ea6Var.f, false);
                        u97Var.a(!ea6Var.e, false);
                        febVar.I = bn9Var;
                        febVar.e.setImageDrawable(new ek5(dhbVar, (byte) 6));
                        febVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof uqb)) {
                        boolean z3 = !mebVar.d2;
                        mebVar.d2 = z3;
                        ((uqb) view).setChecked(z3);
                        mebVar.O1.O(true);
                        if (mebVar.d2) {
                            bw3Var.requestFocus();
                            return;
                        } else {
                            bw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ur(as7 as7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = context;
        this.c = obj;
    }
}
