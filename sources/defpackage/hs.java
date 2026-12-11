package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hs implements me9 {
    public final byte a;
    public final nu7 b;
    public final Object c;
    public final Object d;

    public hs(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (nu7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        vaa vaaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        nu7 nu7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                ns nsVar = (ns) nu7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ms msVar = (ms) view;
                x76 x76Var = (x76) nsVar.g3.get(i);
                if (x76Var.e && !djc.n()) {
                    eVar.showDialog(new os8(eVar, 10, true));
                    return;
                } else if (!y0f.a(x76Var)) {
                    qa6 qa6Var = new qa6(context);
                    qa6Var.a = i;
                    nsVar.h3.v0(qa6Var);
                    y0f.b(x76Var);
                    int i3 = ms.h;
                    msVar.b(true, true);
                    for (int i4 = 0; i4 < nsVar.getChildCount(); i4++) {
                        ms msVar2 = (ms) nsVar.getChildAt(i4);
                        if (msVar2 != msVar) {
                            msVar2.b(false, true);
                        }
                    }
                    ru7.e().k(298, 5, x76Var);
                    return;
                } else {
                    return;
                }
            case 1:
                d25 d25Var = (d25) nu7Var;
                LinkedHashMap linkedHashMap = d25Var.V1;
                b25 b25Var = (b25) obj;
                z15 z15Var = (z15) obj2;
                my0 my0Var = d25Var.c;
                ggc G = d25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        ck.l(d25Var.getContext(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), null, new t15(d25Var, (byte) 2), new s15(d25Var, (byte) 3), false, false, d25Var.H0).U0();
                        return;
                    } else if (b25Var != null) {
                        if (G.I(a25.class)) {
                            d25Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            d25Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            d25Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (z15Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                ye9 ye9Var = d25Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    d25Var.Q1.getClass();
                                    if (size >= 10) {
                                        new m41(my0Var, d25Var.H0).Q(2131623982, 36, jh6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            my0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < d25Var.e2.E.size(); i5++) {
                                    ggc G2 = d25Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < ye9Var.getChildCount(); i6++) {
                                    View childAt = ye9Var.getChildAt(i6);
                                    if ((childAt instanceof vaa) && (user = (vaaVar = (vaa) childAt).getUser()) != null && user.id == user2.id) {
                                        vaaVar.c(containsKey, true);
                                    }
                                }
                                l61 l61Var = d25Var.W1;
                                if (l61Var != null) {
                                    l61Var.c(linkedHashMap.size(), true);
                                    l61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            am.w1(d25Var.l2);
                            if (d25Var.O1) {
                                e7b e7bVar = new e7b(d25Var.getContext(), d25Var.H0, user3, new s15(d25Var, (byte) 1));
                                if (!am.R1()) {
                                    e7bVar.U(d25Var.f1);
                                }
                                e7bVar.show();
                                return;
                            } else if (rjc.b(user3.id)) {
                                j10.v(jh6.a0(null, null, 2131743316, fi3.s(user3.id)), new m41(my0Var, d25Var.H0), 2131624012, 36);
                                return;
                            } else {
                                a35 a35Var = new a35(d25Var.getContext(), d25Var.a, user3.id, xo0.d(xo0.c(1, d25Var.d2)), new t15(d25Var, (byte) 0));
                                long j = user3.id;
                                xk0 xk0Var = d25Var.P1;
                                if (xk0Var != null && xk0Var.a(j)) {
                                    z = true;
                                }
                                a35Var.V0(z);
                                a35Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                nc8 nc8Var = (nc8) nu7Var;
                cf6 cf6Var = (cf6) view;
                hf6 hf6Var = cf6Var.L;
                uz5 I = uz5.I((jkb) obj, new e83(), view);
                I.p(15, -1, jh6.a0(null, null, 2131748535, jh6.x(hf6Var.d, true)));
                I.k();
                I.b(2131232276, jh6.M0(2131747444, null), new b76((ukb) obj2, hf6Var, (byte) 11), false);
                I.l(2131232113, jh6.M0(2131751726, null), new b76(nc8Var, cf6Var, (byte) 12), !hf6Var.e);
                I.l(2131232118, jh6.M0(2131751557, null), new b76(nc8Var, hf6Var, (byte) 13), (nc8Var.N == djc.h(nc8Var.O).e() || nc8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((z29) nu7Var).p0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                i9a i9aVar = (i9a) nu7Var;
                xkc xkcVar = (xkc) obj;
                e83 e83Var = (e83) obj2;
                if (view instanceof rma) {
                    ca7 message = ((rma) view).getMessage();
                    if (message != null) {
                        us3.q(i9aVar.a).v(i9aVar);
                        if (i9aVar.X1 != null) {
                            gf4.H(i9aVar.a).g(i9aVar.X1.F0());
                            i9aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                i9aVar.X1 = message;
                                us3.q(i9aVar.a).a(T0, message, i9aVar);
                                gf4.H(i9aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        i9aVar.W1.a(message);
                        i9a i9aVar2 = i9aVar.R1;
                        if (i9aVar2 != null) {
                            i9aVar2.dismiss();
                        }
                        i9aVar.dismiss();
                        return;
                    }
                    return;
                }
                ggc G3 = i9aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new i9a(i9aVar.getContext(), true, i9aVar, xkcVar, e83Var).show();
                        return;
                    } else if (i7 == 2) {
                        i9aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        i9aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        i9aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                zgb zgbVar = (zgb) nu7Var;
                Context context2 = (Context) obj2;
                qjb qjbVar = (qjb) obj;
                jw3 jw3Var = zgbVar.Q1;
                jw3 jw3Var2 = zgbVar.P1;
                ggc G4 = zgbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(xgb.class) && (webPage = zgbVar.X1) != null && !zgb.W0(webPage)) {
                        tgb tgbVar = new tgb(context2, zgbVar.a);
                        yb6 yb6Var = new yb6();
                        yb6Var.c = jw3Var2.d.getText().toString();
                        if (zgbVar.d2) {
                            str = jw3Var.d.getText().toString();
                        }
                        yb6Var.b = str;
                        TLRPC.WebPage webPage2 = zgbVar.X1;
                        yb6Var.d = webPage2;
                        yb6Var.e = zgbVar.f2;
                        yb6Var.f = zgbVar.e2;
                        ox9 ox9Var = new ox9(zgbVar, (byte) 16);
                        tgbVar.H = yb6Var;
                        if (webPage2 != null && (webPage2.photo != null || ca7.K4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        db7 db7Var = tgbVar.y;
                        db7Var.setVisibility(i2);
                        tgbVar.f.b(tgbVar.a, yb6Var, false);
                        tgbVar.x.a(!yb6Var.f, false);
                        db7Var.a(!yb6Var.e, false);
                        tgbVar.I = ox9Var;
                        tgbVar.e.setImageDrawable(new wl5(qjbVar, (byte) 7));
                        tgbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof ftb)) {
                        boolean z3 = !zgbVar.d2;
                        zgbVar.d2 = z3;
                        ((ftb) view).setChecked(z3);
                        zgbVar.O1.O(true);
                        if (zgbVar.d2) {
                            jw3Var.requestFocus();
                            return;
                        } else {
                            jw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public hs(nu7 nu7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = nu7Var;
        this.d = context;
        this.c = obj;
    }
}
