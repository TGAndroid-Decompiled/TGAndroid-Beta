package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hr implements ib9 {
    public final byte a;
    public final kr7 b;
    public final Object c;
    public final Object d;

    public hr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (kr7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        a8a a8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        kr7 kr7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                nr nrVar = (nr) kr7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                mr mrVar = (mr) view;
                i56 i56Var = (i56) nrVar.f3.get(i);
                if (i56Var.e && !dgc.n()) {
                    eVar.showDialog(new op8(eVar, 10, true));
                    return;
                } else if (!uxe.a(i56Var)) {
                    b86 b86Var = new b86(context);
                    b86Var.a = i;
                    nrVar.g3.v0(b86Var);
                    uxe.b(i56Var);
                    int i3 = mr.h;
                    mrVar.b(true, true);
                    for (int i4 = 0; i4 < nrVar.getChildCount(); i4++) {
                        mr mrVar2 = (mr) nrVar.getChildAt(i4);
                        if (mrVar2 != mrVar) {
                            mrVar2.b(false, true);
                        }
                    }
                    or7.e().k(296, 5, i56Var);
                    return;
                } else {
                    return;
                }
            case 1:
                pz4 pz4Var = (pz4) kr7Var;
                LinkedHashMap linkedHashMap = pz4Var.V1;
                nz4 nz4Var = (nz4) obj;
                lz4 lz4Var = (lz4) obj2;
                px0 px0Var = pz4Var.c;
                hdc G = pz4Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        ij.l(pz4Var.getContext(), ue6.M0(2131751195, null), ue6.M0(2131751200, null), null, new fz4(pz4Var, (byte) 2), new ez4(pz4Var, (byte) 3), false, false, pz4Var.H0).W0();
                        return;
                    } else if (nz4Var != null) {
                        if (G.I(mz4.class)) {
                            pz4Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            pz4Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            pz4Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (lz4Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                ub9 ub9Var = pz4Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    pz4Var.Q1.getClass();
                                    if (size >= 10) {
                                        new p31(px0Var, pz4Var.H0).Q(2131623982, 36, ue6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            px0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < pz4Var.e2.E.size(); i5++) {
                                    hdc G2 = pz4Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < ub9Var.getChildCount(); i6++) {
                                    View childAt = ub9Var.getChildAt(i6);
                                    if ((childAt instanceof a8a) && (user = (a8aVar = (a8a) childAt).getUser()) != null && user.id == user2.id) {
                                        a8aVar.c(containsKey, true);
                                    }
                                }
                                o51 o51Var = pz4Var.W1;
                                if (o51Var != null) {
                                    o51Var.c(linkedHashMap.size(), true);
                                    o51Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            gl.u1(pz4Var.l2);
                            if (pz4Var.O1) {
                                y3b y3bVar = new y3b(pz4Var.getContext(), pz4Var.H0, user3, new ez4(pz4Var, (byte) 1));
                                if (!gl.P1()) {
                                    y3bVar.U(pz4Var.f1);
                                }
                                y3bVar.show();
                                return;
                            } else if (rgc.b(user3.id)) {
                                m00.v(ue6.a0(null, null, 2131743387, bh3.s(user3.id)), new p31(px0Var, pz4Var.H0), 2131624012, 36);
                                return;
                            } else {
                                m05 m05Var = new m05(pz4Var.getContext(), pz4Var.a, user3.id, zn0.d(zn0.c(1, pz4Var.d2)), new fz4(pz4Var, (byte) 0));
                                long j = user3.id;
                                yj0 yj0Var = pz4Var.P1;
                                if (yj0Var != null && yj0Var.a(j)) {
                                    z = true;
                                }
                                m05Var.V0(z);
                                m05Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                l98 l98Var = (l98) kr7Var;
                nc6 nc6Var = (nc6) view;
                sc6 sc6Var = nc6Var.L;
                hx5 I = hx5.I((dhb) obj, new d73(), view);
                I.p(15, -1, ue6.a0(null, null, 2131748554, ue6.x(sc6Var.d, true)));
                I.k();
                I.b(2131232274, ue6.M0(2131747503, null), new c96((ohb) obj2, sc6Var, (byte) 5), false);
                I.l(2131232111, ue6.M0(2131751724, null), new c96(l98Var, nc6Var, (byte) 6), !sc6Var.e);
                I.l(2131232116, ue6.M0(2131751555, null), new c96(l98Var, sc6Var, (byte) 7), (l98Var.N == dgc.h(l98Var.O).e() || l98Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((sz8) kr7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                m6a m6aVar = (m6a) kr7Var;
                vhc vhcVar = (vhc) obj;
                d73 d73Var = (d73) obj2;
                if (view instanceof uja) {
                    z77 message = ((uja) view).getMessage();
                    if (message != null) {
                        sr3.q(m6aVar.a).v(m6aVar);
                        if (m6aVar.X1 != null) {
                            ud4.H(m6aVar.a).g(m6aVar.X1.F0());
                            m6aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                m6aVar.X1 = message;
                                sr3.q(m6aVar.a).a(S0, message, m6aVar);
                                ud4.H(m6aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        m6aVar.W1.a(message);
                        m6a m6aVar2 = m6aVar.R1;
                        if (m6aVar2 != null) {
                            m6aVar2.dismiss();
                        }
                        m6aVar.dismiss();
                        return;
                    }
                    return;
                }
                hdc G3 = m6aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new m6a(m6aVar.getContext(), true, m6aVar, vhcVar, d73Var).show();
                        return;
                    } else if (i7 == 2) {
                        m6aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        m6aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        m6aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                tdb tdbVar = (tdb) kr7Var;
                Context context2 = (Context) obj2;
                kgb kgbVar = (kgb) obj;
                hv3 hv3Var = tdbVar.Q1;
                hv3 hv3Var2 = tdbVar.P1;
                hdc G4 = tdbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(rdb.class) && (webPage = tdbVar.X1) != null && !tdb.W0(webPage)) {
                        mdb mdbVar = new mdb(context2, tdbVar.a);
                        k96 k96Var = new k96();
                        k96Var.c = hv3Var2.d.getText().toString();
                        if (tdbVar.d2) {
                            str = hv3Var.d.getText().toString();
                        }
                        k96Var.b = str;
                        TLRPC.WebPage webPage2 = tdbVar.X1;
                        k96Var.d = webPage2;
                        k96Var.e = tdbVar.f2;
                        k96Var.f = tdbVar.e2;
                        lm9 lm9Var = new lm9(tdbVar, (byte) 16);
                        mdbVar.H = k96Var;
                        if (webPage2 != null && (webPage2.photo != null || z77.J4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        a97 a97Var = mdbVar.y;
                        a97Var.setVisibility(i2);
                        mdbVar.f.b(mdbVar.a, k96Var, false);
                        mdbVar.x.a(!k96Var.f, false);
                        a97Var.a(!k96Var.e, false);
                        mdbVar.I = lm9Var;
                        mdbVar.e.setImageDrawable(new jj5(kgbVar, (byte) 6));
                        mdbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof bqb)) {
                        boolean z3 = !tdbVar.d2;
                        tdbVar.d2 = z3;
                        ((bqb) view).setChecked(z3);
                        tdbVar.O1.O(true);
                        if (tdbVar.d2) {
                            hv3Var.requestFocus();
                            return;
                        } else {
                            hv3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public hr(kr7 kr7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = kr7Var;
        this.d = context;
        this.c = obj;
    }
}
