package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hr implements eb9 {
    public final byte a;
    public final gr7 b;
    public final Object c;
    public final Object d;

    public hr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (gr7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        w7a w7aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        gr7 gr7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                nr nrVar = (nr) gr7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                mr mrVar = (mr) view;
                i56 i56Var = (i56) nrVar.f3.get(i);
                if (i56Var.e && !yfc.n()) {
                    eVar.showDialog(new kp8(eVar, 10, true));
                    return;
                } else if (!qxe.a(i56Var)) {
                    b86 b86Var = new b86(context);
                    b86Var.a = i;
                    nrVar.g3.v0(b86Var);
                    qxe.b(i56Var);
                    int i3 = mr.h;
                    mrVar.b(true, true);
                    for (int i4 = 0; i4 < nrVar.getChildCount(); i4++) {
                        mr mrVar2 = (mr) nrVar.getChildAt(i4);
                        if (mrVar2 != mrVar) {
                            mrVar2.b(false, true);
                        }
                    }
                    kr7.e().k(296, 5, i56Var);
                    return;
                } else {
                    return;
                }
            case 1:
                pz4 pz4Var = (pz4) gr7Var;
                LinkedHashMap linkedHashMap = pz4Var.V1;
                nz4 nz4Var = (nz4) obj;
                lz4 lz4Var = (lz4) obj2;
                px0 px0Var = pz4Var.c;
                cdc G = pz4Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        ij.l(pz4Var.getContext(), ue6.M0(2131751195, null), ue6.M0(2131751200, null), null, new fz4(pz4Var, (byte) 2), new ez4(pz4Var, (byte) 3), false, false, pz4Var.H0).W0();
                        return;
                    } else if (nz4Var != null) {
                        if (G.H(mz4.class)) {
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
                                qb9 qb9Var = pz4Var.j1;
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
                                    cdc G2 = pz4Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < qb9Var.getChildCount(); i6++) {
                                    View childAt = qb9Var.getChildAt(i6);
                                    if ((childAt instanceof w7a) && (user = (w7aVar = (w7a) childAt).getUser()) != null && user.id == user2.id) {
                                        w7aVar.c(containsKey, true);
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
                                u3b u3bVar = new u3b(pz4Var.getContext(), pz4Var.H0, user3, new ez4(pz4Var, (byte) 1));
                                if (!gl.P1()) {
                                    u3bVar.U(pz4Var.f1);
                                }
                                u3bVar.show();
                                return;
                            } else if (lgc.b(user3.id)) {
                                m00.v(ue6.a0(null, null, 2131743389, bh3.s(user3.id)), new p31(px0Var, pz4Var.H0), 2131624012, 36);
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
                h98 h98Var = (h98) gr7Var;
                nc6 nc6Var = (nc6) view;
                sc6 sc6Var = nc6Var.L;
                hx5 I = hx5.I((zgb) obj, new d73(), view);
                I.p(15, -1, ue6.a0(null, null, 2131748554, ue6.x(sc6Var.d, true)));
                I.k();
                I.b(2131232274, ue6.M0(2131747505, null), new c96((khb) obj2, sc6Var, (byte) 5), false);
                I.l(2131232111, ue6.M0(2131751724, null), new c96(h98Var, nc6Var, (byte) 6), !sc6Var.e);
                I.l(2131232116, ue6.M0(2131751555, null), new c96(h98Var, sc6Var, (byte) 7), (h98Var.N == yfc.h(h98Var.O).e() || h98Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((oz8) gr7Var).n0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                i6a i6aVar = (i6a) gr7Var;
                phc phcVar = (phc) obj;
                d73 d73Var = (d73) obj2;
                if (view instanceof qja) {
                    z77 message = ((qja) view).getMessage();
                    if (message != null) {
                        sr3.q(i6aVar.a).v(i6aVar);
                        if (i6aVar.X1 != null) {
                            ud4.H(i6aVar.a).g(i6aVar.X1.F0());
                            i6aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                i6aVar.X1 = message;
                                sr3.q(i6aVar.a).a(S0, message, i6aVar);
                                ud4.H(i6aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        i6aVar.W1.a(message);
                        i6a i6aVar2 = i6aVar.R1;
                        if (i6aVar2 != null) {
                            i6aVar2.dismiss();
                        }
                        i6aVar.dismiss();
                        return;
                    }
                    return;
                }
                cdc G3 = i6aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new i6a(i6aVar.getContext(), true, i6aVar, phcVar, d73Var).show();
                        return;
                    } else if (i7 == 2) {
                        i6aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        i6aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        i6aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                odb odbVar = (odb) gr7Var;
                Context context2 = (Context) obj2;
                ggb ggbVar = (ggb) obj;
                hv3 hv3Var = odbVar.Q1;
                hv3 hv3Var2 = odbVar.P1;
                cdc G4 = odbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.H(mdb.class) && (webPage = odbVar.X1) != null && !odb.W0(webPage)) {
                        idb idbVar = new idb(context2, odbVar.a);
                        k96 k96Var = new k96();
                        k96Var.c = hv3Var2.d.getText().toString();
                        if (odbVar.d2) {
                            str = hv3Var.d.getText().toString();
                        }
                        k96Var.b = str;
                        TLRPC.WebPage webPage2 = odbVar.X1;
                        k96Var.d = webPage2;
                        k96Var.e = odbVar.f2;
                        k96Var.f = odbVar.e2;
                        hm9 hm9Var = new hm9(odbVar, (byte) 16);
                        idbVar.H = k96Var;
                        if (webPage2 != null && (webPage2.photo != null || z77.J4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        a97 a97Var = idbVar.y;
                        a97Var.setVisibility(i2);
                        idbVar.f.b(idbVar.a, k96Var, false);
                        idbVar.x.a(!k96Var.f, false);
                        a97Var.a(!k96Var.e, false);
                        idbVar.I = hm9Var;
                        idbVar.e.setImageDrawable(new jj5(ggbVar, (byte) 6));
                        idbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof wpb)) {
                        boolean z3 = !odbVar.d2;
                        odbVar.d2 = z3;
                        ((wpb) view).setChecked(z3);
                        odbVar.O1.O(true);
                        if (odbVar.d2) {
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

    public hr(gr7 gr7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.d = context;
        this.c = obj;
    }
}
