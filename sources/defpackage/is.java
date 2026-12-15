package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class is implements uf9 {
    public final byte a;
    public final qv7 b;
    public final Object c;
    public final Object d;

    public is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (qv7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        fca fcaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        qv7 qv7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                os osVar = (os) qv7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                y86 y86Var = (y86) osVar.g3.get(i);
                if (y86Var.e && !ilc.n()) {
                    eVar.showDialog(new ut8(eVar, 10, true));
                    return;
                } else if (!i3f.a(y86Var)) {
                    rb6 rb6Var = new rb6(context);
                    rb6Var.a = i;
                    osVar.h3.v0(rb6Var);
                    i3f.b(y86Var);
                    int i3 = ns.h;
                    nsVar.b(true, true);
                    for (int i4 = 0; i4 < osVar.getChildCount(); i4++) {
                        ns nsVar2 = (ns) osVar.getChildAt(i4);
                        if (nsVar2 != nsVar) {
                            nsVar2.b(false, true);
                        }
                    }
                    uv7.e().k(298, 5, y86Var);
                    return;
                } else {
                    return;
                }
            case 1:
                w25 w25Var = (w25) qv7Var;
                LinkedHashMap linkedHashMap = w25Var.V1;
                u25 u25Var = (u25) obj;
                s25 s25Var = (s25) obj2;
                my0 my0Var = w25Var.c;
                kic G = w25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        dk.l(w25Var.getContext(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), null, new m25(w25Var, (byte) 2), new l25(w25Var, (byte) 3), false, false, w25Var.H0).O2();
                        return;
                    } else if (u25Var != null) {
                        if (G.J(t25.class)) {
                            w25Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            w25Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            w25Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (s25Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                gg9 gg9Var = w25Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    w25Var.Q1.getClass();
                                    if (size >= 10) {
                                        new m41(my0Var, w25Var.H0).Q(2131623982, 36, ki6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                for (int i5 = 0; i5 < w25Var.e2.E.size(); i5++) {
                                    kic G2 = w25Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < gg9Var.getChildCount(); i6++) {
                                    View childAt = gg9Var.getChildAt(i6);
                                    if ((childAt instanceof fca) && (user = (fcaVar = (fca) childAt).getUser()) != null && user.id == user2.id) {
                                        fcaVar.c(containsKey, true);
                                    }
                                }
                                o61 o61Var = w25Var.W1;
                                if (o61Var != null) {
                                    o61Var.c(linkedHashMap.size(), true);
                                    o61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            bm.w1(w25Var.l2);
                            if (w25Var.O1) {
                                x8b x8bVar = new x8b(w25Var.getContext(), w25Var.H0, user3, new l25(w25Var, (byte) 1));
                                if (!bm.R1()) {
                                    x8bVar.U(w25Var.f1);
                                }
                                x8bVar.show();
                                return;
                            } else if (wlc.b(user3.id)) {
                                o40.w(ki6.a0(null, null, 2131743300, si3.s(user3.id)), new m41(my0Var, w25Var.H0), 2131624012, 36);
                                return;
                            } else {
                                s35 s35Var = new s35(w25Var.getContext(), w25Var.a, user3.id, xo0.d(xo0.c(1, w25Var.d2)), new m25(w25Var, (byte) 0));
                                long j = user3.id;
                                xk0 xk0Var = w25Var.P1;
                                if (xk0Var != null && xk0Var.a(j)) {
                                    z = true;
                                }
                                s35Var.V0(z);
                                s35Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                vd8 vd8Var = (vd8) qv7Var;
                dg6 dg6Var = (dg6) view;
                ig6 ig6Var = dg6Var.L;
                v06 I = v06.I((hmb) obj, new s83(), view);
                I.p(15, -1, ki6.a0(null, null, 2131748526, ki6.x(ig6Var.d, true)));
                I.k();
                I.b(2131232276, ki6.M0(2131747428, null), new d86((smb) obj2, ig6Var, (byte) 10), false);
                I.l(2131232113, ki6.M0(2131751726, null), new d86(vd8Var, dg6Var, (byte) 11), !ig6Var.e);
                I.l(2131232118, ki6.M0(2131751557, null), new d86(vd8Var, ig6Var, (byte) 12), (vd8Var.N == ilc.h(vd8Var.O).e() || vd8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((h49) qv7Var).p0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                taa taaVar = (taa) qv7Var;
                cnc cncVar = (cnc) obj;
                s83 s83Var = (s83) obj2;
                if (view instanceof hoa) {
                    db7 message = ((hoa) view).getMessage();
                    if (message != null) {
                        lt3.q(taaVar.a).v(taaVar);
                        if (taaVar.X1 != null) {
                            xf4.H(taaVar.a).g(taaVar.X1.F0());
                            taaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                taaVar.X1 = message;
                                lt3.q(taaVar.a).a(T0, message, taaVar);
                                xf4.H(taaVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        taaVar.W1.a(message);
                        taa taaVar2 = taaVar.R1;
                        if (taaVar2 != null) {
                            taaVar2.dismiss();
                        }
                        taaVar.dismiss();
                        return;
                    }
                    return;
                }
                kic G3 = taaVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new taa(taaVar.getContext(), true, taaVar, cncVar, s83Var).show();
                        return;
                    } else if (i7 == 2) {
                        taaVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        taaVar.X0();
                        return;
                    } else if (i7 == 4) {
                        taaVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                xib xibVar = (xib) qv7Var;
                Context context2 = (Context) obj2;
                olb olbVar = (olb) obj;
                ax3 ax3Var = xibVar.Q1;
                ax3 ax3Var2 = xibVar.P1;
                kic G4 = xibVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(vib.class) && (webPage = xibVar.X1) != null && !xib.W0(webPage)) {
                        rib ribVar = new rib(context2, xibVar.a);
                        zc6 zc6Var = new zc6();
                        zc6Var.c = ax3Var2.d.getText().toString();
                        if (xibVar.d2) {
                            str = ax3Var.d.getText().toString();
                        }
                        zc6Var.b = str;
                        TLRPC.WebPage webPage2 = xibVar.X1;
                        zc6Var.d = webPage2;
                        zc6Var.e = xibVar.f2;
                        zc6Var.f = xibVar.e2;
                        kp9 kp9Var = new kp9(xibVar, (byte) 18);
                        ribVar.H = zc6Var;
                        if (webPage2 != null && (webPage2.photo != null || db7.M4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        ec7 ec7Var = ribVar.y;
                        ec7Var.setVisibility(i2);
                        ribVar.f.b(ribVar.a, zc6Var, false);
                        ribVar.x.a(!zc6Var.f, false);
                        ec7Var.a(!zc6Var.e, false);
                        ribVar.I = kp9Var;
                        ribVar.e.setImageDrawable(new wm5(olbVar, (byte) 7));
                        ribVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof evb)) {
                        boolean z3 = !xibVar.d2;
                        xibVar.d2 = z3;
                        ((evb) view).setChecked(z3);
                        xibVar.O1.O(true);
                        if (xibVar.d2) {
                            ax3Var.requestFocus();
                            return;
                        } else {
                            ax3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public is(qv7 qv7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.d = context;
        this.c = obj;
    }
}
