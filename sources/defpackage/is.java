package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class is implements of9 {
    public final byte a;
    public final kv7 b;
    public final Object c;
    public final Object d;

    public is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (kv7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        zba zbaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        kv7 kv7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                os osVar = (os) kv7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                t86 t86Var = (t86) osVar.g3.get(i);
                if (t86Var.e && !wkc.n()) {
                    eVar.showDialog(new ot8(eVar, 10, true));
                    return;
                } else if (!u2f.a(t86Var)) {
                    mb6 mb6Var = new mb6(context);
                    mb6Var.a = i;
                    osVar.h3.v0(mb6Var);
                    u2f.b(t86Var);
                    int i3 = ns.h;
                    nsVar.b(true, true);
                    for (int i4 = 0; i4 < osVar.getChildCount(); i4++) {
                        ns nsVar2 = (ns) osVar.getChildAt(i4);
                        if (nsVar2 != nsVar) {
                            nsVar2.b(false, true);
                        }
                    }
                    ov7.e().k(298, 5, t86Var);
                    return;
                } else {
                    return;
                }
            case 1:
                r25 r25Var = (r25) kv7Var;
                LinkedHashMap linkedHashMap = r25Var.V1;
                p25 p25Var = (p25) obj;
                n25 n25Var = (n25) obj2;
                my0 my0Var = r25Var.c;
                zhc G = r25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        dk.l(r25Var.getContext(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), null, new h25(r25Var, (byte) 2), new g25(r25Var, (byte) 3), false, false, r25Var.H0).O2();
                        return;
                    } else if (p25Var != null) {
                        if (G.J(o25.class)) {
                            r25Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            r25Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            r25Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (n25Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                ag9 ag9Var = r25Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    r25Var.Q1.getClass();
                                    if (size >= 10) {
                                        new m41(my0Var, r25Var.H0).Q(2131623982, 36, fi6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                for (int i5 = 0; i5 < r25Var.e2.E.size(); i5++) {
                                    zhc G2 = r25Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < ag9Var.getChildCount(); i6++) {
                                    View childAt = ag9Var.getChildAt(i6);
                                    if ((childAt instanceof zba) && (user = (zbaVar = (zba) childAt).getUser()) != null && user.id == user2.id) {
                                        zbaVar.c(containsKey, true);
                                    }
                                }
                                o61 o61Var = r25Var.W1;
                                if (o61Var != null) {
                                    o61Var.c(linkedHashMap.size(), true);
                                    o61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            bm.w1(r25Var.l2);
                            if (r25Var.O1) {
                                q8b q8bVar = new q8b(r25Var.getContext(), r25Var.H0, user3, new g25(r25Var, (byte) 1));
                                if (!bm.R1()) {
                                    q8bVar.U(r25Var.f1);
                                }
                                q8bVar.show();
                                return;
                            } else if (klc.b(user3.id)) {
                                o40.w(fi6.a0(null, null, 2131743300, ri3.s(user3.id)), new m41(my0Var, r25Var.H0), 2131624012, 36);
                                return;
                            } else {
                                n35 n35Var = new n35(r25Var.getContext(), r25Var.a, user3.id, xo0.d(xo0.c(1, r25Var.d2)), new h25(r25Var, (byte) 0));
                                long j = user3.id;
                                xk0 xk0Var = r25Var.P1;
                                if (xk0Var != null && xk0Var.a(j)) {
                                    z = true;
                                }
                                n35Var.V0(z);
                                n35Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                pd8 pd8Var = (pd8) kv7Var;
                yf6 yf6Var = (yf6) view;
                dg6 dg6Var = yf6Var.L;
                q06 I = q06.I((vlb) obj, new s83(), view);
                I.p(15, -1, fi6.a0(null, null, 2131748526, fi6.x(dg6Var.d, true)));
                I.k();
                I.b(2131232276, fi6.M0(2131747428, null), new x76((gmb) obj2, dg6Var, (byte) 10), false);
                I.l(2131232113, fi6.M0(2131751726, null), new x76(pd8Var, yf6Var, (byte) 11), !dg6Var.e);
                I.l(2131232118, fi6.M0(2131751557, null), new x76(pd8Var, dg6Var, (byte) 12), (pd8Var.N == wkc.h(pd8Var.O).e() || pd8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((b49) kv7Var).p0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                naa naaVar = (naa) kv7Var;
                qmc qmcVar = (qmc) obj;
                s83 s83Var = (s83) obj2;
                if (view instanceof boa) {
                    xa7 message = ((boa) view).getMessage();
                    if (message != null) {
                        it3.q(naaVar.a).v(naaVar);
                        if (naaVar.X1 != null) {
                            uf4.H(naaVar.a).g(naaVar.X1.F0());
                            naaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                naaVar.X1 = message;
                                it3.q(naaVar.a).a(T0, message, naaVar);
                                uf4.H(naaVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        naaVar.W1.a(message);
                        naa naaVar2 = naaVar.R1;
                        if (naaVar2 != null) {
                            naaVar2.dismiss();
                        }
                        naaVar.dismiss();
                        return;
                    }
                    return;
                }
                zhc G3 = naaVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new naa(naaVar.getContext(), true, naaVar, qmcVar, s83Var).show();
                        return;
                    } else if (i7 == 2) {
                        naaVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        naaVar.X0();
                        return;
                    } else if (i7 == 4) {
                        naaVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                lib libVar = (lib) kv7Var;
                Context context2 = (Context) obj2;
                clb clbVar = (clb) obj;
                xw3 xw3Var = libVar.Q1;
                xw3 xw3Var2 = libVar.P1;
                zhc G4 = libVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(jib.class) && (webPage = libVar.X1) != null && !lib.W0(webPage)) {
                        fib fibVar = new fib(context2, libVar.a);
                        uc6 uc6Var = new uc6();
                        uc6Var.c = xw3Var2.d.getText().toString();
                        if (libVar.d2) {
                            str = xw3Var.d.getText().toString();
                        }
                        uc6Var.b = str;
                        TLRPC.WebPage webPage2 = libVar.X1;
                        uc6Var.d = webPage2;
                        uc6Var.e = libVar.f2;
                        uc6Var.f = libVar.e2;
                        kq9 kq9Var = new kq9(libVar, (byte) 17);
                        fibVar.H = uc6Var;
                        if (webPage2 != null && (webPage2.photo != null || xa7.M4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        xb7 xb7Var = fibVar.y;
                        xb7Var.setVisibility(i2);
                        fibVar.f.b(fibVar.a, uc6Var, false);
                        fibVar.x.a(!uc6Var.f, false);
                        xb7Var.a(!uc6Var.e, false);
                        fibVar.I = kq9Var;
                        fibVar.e.setImageDrawable(new rm5(clbVar, (byte) 7));
                        fibVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof tub)) {
                        boolean z3 = !libVar.d2;
                        libVar.d2 = z3;
                        ((tub) view).setChecked(z3);
                        libVar.O1.O(true);
                        if (libVar.d2) {
                            xw3Var.requestFocus();
                            return;
                        } else {
                            xw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public is(kv7 kv7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = kv7Var;
        this.d = context;
        this.c = obj;
    }
}
