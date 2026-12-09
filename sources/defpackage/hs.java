package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hs implements ve9 {
    public final byte a;
    public final zu7 b;
    public final Object c;
    public final Object d;

    public hs(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (zu7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        cba cbaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        zu7 zu7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                ns nsVar = (ns) zu7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ms msVar = (ms) view;
                z76 z76Var = (z76) nsVar.g3.get(i);
                if (z76Var.e && !njc.n()) {
                    eVar.showDialog(new ys8(eVar, 10, true));
                    return;
                } else if (!h1f.a(z76Var)) {
                    sa6 sa6Var = new sa6(context);
                    sa6Var.a = i;
                    nsVar.h3.v0(sa6Var);
                    h1f.b(z76Var);
                    int i3 = ms.h;
                    msVar.b(true, true);
                    for (int i4 = 0; i4 < nsVar.getChildCount(); i4++) {
                        ms msVar2 = (ms) nsVar.getChildAt(i4);
                        if (msVar2 != msVar) {
                            msVar2.b(false, true);
                        }
                    }
                    dv7.e().k(298, 5, z76Var);
                    return;
                } else {
                    return;
                }
            case 1:
                d25 d25Var = (d25) zu7Var;
                LinkedHashMap linkedHashMap = d25Var.V1;
                b25 b25Var = (b25) obj;
                z15 z15Var = (z15) obj2;
                my0 my0Var = d25Var.c;
                sgc G = d25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        dk.l(d25Var.getContext(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), null, new t15(d25Var, (byte) 2), new s15(d25Var, (byte) 3), false, false, d25Var.H0).P0();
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
                                hf9 hf9Var = d25Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    d25Var.Q1.getClass();
                                    if (size >= 10) {
                                        new m41(my0Var, d25Var.H0).Q(2131623982, 36, kh6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                    sgc G2 = d25Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < hf9Var.getChildCount(); i6++) {
                                    View childAt = hf9Var.getChildAt(i6);
                                    if ((childAt instanceof cba) && (user = (cbaVar = (cba) childAt).getUser()) != null && user.id == user2.id) {
                                        cbaVar.c(containsKey, true);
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
                            bm.w1(d25Var.l2);
                            if (d25Var.O1) {
                                i7b i7bVar = new i7b(d25Var.getContext(), d25Var.H0, user3, new s15(d25Var, (byte) 1));
                                if (!bm.R1()) {
                                    i7bVar.U(d25Var.f1);
                                }
                                i7bVar.show();
                                return;
                            } else if (bkc.b(user3.id)) {
                                k10.v(kh6.a0(null, null, 2131743330, gi3.s(user3.id)), new m41(my0Var, d25Var.H0), 2131624012, 36);
                                return;
                            } else {
                                a35 a35Var = new a35(d25Var.getContext(), d25Var.a, user3.id, wo0.d(wo0.c(1, d25Var.d2)), new t15(d25Var, (byte) 0));
                                long j = user3.id;
                                wk0 wk0Var = d25Var.P1;
                                if (wk0Var != null && wk0Var.a(j)) {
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
                wc8 wc8Var = (wc8) zu7Var;
                df6 df6Var = (df6) view;
                if6 if6Var = df6Var.L;
                wz5 I = wz5.I((okb) obj, new g83(), view);
                I.p(15, -1, kh6.a0(null, null, 2131748543, kh6.x(if6Var.d, true)));
                I.k();
                I.b(2131232276, kh6.M0(2131747452, null), new g76((zkb) obj2, if6Var, (byte) 10), false);
                I.l(2131232113, kh6.M0(2131751725, null), new g76(wc8Var, df6Var, (byte) 11), !if6Var.e);
                I.l(2131232118, kh6.M0(2131751556, null), new g76(wc8Var, if6Var, (byte) 12), (wc8Var.N == njc.h(wc8Var.O).e() || wc8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((k39) zu7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                q9a q9aVar = (q9a) zu7Var;
                glc glcVar = (glc) obj;
                g83 g83Var = (g83) obj2;
                if (view instanceof yma) {
                    pa7 message = ((yma) view).getMessage();
                    if (message != null) {
                        ws3.q(q9aVar.a).v(q9aVar);
                        if (q9aVar.X1 != null) {
                            hf4.H(q9aVar.a).g(q9aVar.X1.F0());
                            q9aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                q9aVar.X1 = message;
                                ws3.q(q9aVar.a).a(T0, message, q9aVar);
                                hf4.H(q9aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        q9aVar.W1.a(message);
                        q9a q9aVar2 = q9aVar.R1;
                        if (q9aVar2 != null) {
                            q9aVar2.dismiss();
                        }
                        q9aVar.dismiss();
                        return;
                    }
                    return;
                }
                sgc G3 = q9aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new q9a(q9aVar.getContext(), true, q9aVar, glcVar, g83Var).show();
                        return;
                    } else if (i7 == 2) {
                        q9aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        q9aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        q9aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ehb ehbVar = (ehb) zu7Var;
                Context context2 = (Context) obj2;
                vjb vjbVar = (vjb) obj;
                lw3 lw3Var = ehbVar.Q1;
                lw3 lw3Var2 = ehbVar.P1;
                sgc G4 = ehbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(chb.class) && (webPage = ehbVar.X1) != null && !ehb.W0(webPage)) {
                        xgb xgbVar = new xgb(context2, ehbVar.a);
                        zb6 zb6Var = new zb6();
                        zb6Var.c = lw3Var2.d.getText().toString();
                        if (ehbVar.d2) {
                            str = lw3Var.d.getText().toString();
                        }
                        zb6Var.b = str;
                        TLRPC.WebPage webPage2 = ehbVar.X1;
                        zb6Var.d = webPage2;
                        zb6Var.e = ehbVar.f2;
                        zb6Var.f = ehbVar.e2;
                        xx9 xx9Var = new xx9(ehbVar, (byte) 16);
                        xgbVar.H = zb6Var;
                        if (webPage2 != null && (webPage2.photo != null || pa7.K4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        qb7 qb7Var = xgbVar.y;
                        qb7Var.setVisibility(i2);
                        xgbVar.f.b(xgbVar.a, zb6Var, false);
                        xgbVar.x.a(!zb6Var.f, false);
                        qb7Var.a(!zb6Var.e, false);
                        xgbVar.I = xx9Var;
                        xgbVar.e.setImageDrawable(new xl5(vjbVar, (byte) 7));
                        xgbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof ktb)) {
                        boolean z3 = !ehbVar.d2;
                        ehbVar.d2 = z3;
                        ((ktb) view).setChecked(z3);
                        ehbVar.O1.O(true);
                        if (ehbVar.d2) {
                            lw3Var.requestFocus();
                            return;
                        } else {
                            lw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public hs(zu7 zu7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = zu7Var;
        this.d = context;
        this.c = obj;
    }
}
