package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ir implements fa9 {
    public final byte a;
    public final hq7 b;
    public final Object c;
    public final Object d;

    public ir(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (hq7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        w6a w6aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        int i2 = 8;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        hq7 hq7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                or orVar = (or) hq7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                nr nrVar = (nr) view;
                l46 l46Var = (l46) orVar.f3.get(i);
                if (l46Var.e && !wec.n()) {
                    eVar.showDialog(new io8(eVar, 10, true));
                    return;
                } else if (!kwe.a(l46Var)) {
                    f76 f76Var = new f76(context);
                    f76Var.a = i;
                    orVar.g3.v0(f76Var);
                    kwe.b(l46Var);
                    int i3 = nr.h;
                    nrVar.b(true, true);
                    for (int i4 = 0; i4 < orVar.getChildCount(); i4++) {
                        nr nrVar2 = (nr) orVar.getChildAt(i4);
                        if (nrVar2 != nrVar) {
                            nrVar2.b(false, true);
                        }
                    }
                    lq7.e().k(296, 5, l46Var);
                    return;
                } else {
                    return;
                }
            case 1:
                ty4 ty4Var = (ty4) hq7Var;
                LinkedHashMap linkedHashMap = ty4Var.Z1;
                ry4 ry4Var = (ry4) obj;
                py4 py4Var = (py4) obj2;
                ex0 ex0Var = ty4Var.c;
                acc G = ty4Var.i2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        jj.l(ty4Var.getContext(), xd6.M0(2131751195, null), xd6.M0(2131751200, null), null, new jy4(ty4Var, (byte) 2), new iy4(ty4Var, (byte) 3), false, false, ty4Var.J0).p1();
                        return;
                    } else if (ry4Var != null) {
                        if (G.H(qy4.class)) {
                            ty4Var.i1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            ty4Var.i1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            ty4Var.i1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (py4Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                ra9 ra9Var = ty4Var.n1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    ty4Var.U1.getClass();
                                    if (size >= 10) {
                                        new e31(ex0Var, ty4Var.J0).Q(2131623982, 36, xd6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            ex0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < ty4Var.i2.E.size(); i5++) {
                                    acc G2 = ty4Var.i2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < ra9Var.getChildCount(); i6++) {
                                    View childAt = ra9Var.getChildAt(i6);
                                    if ((childAt instanceof w6a) && (user = (w6aVar = (w6a) childAt).getUser()) != null && user.id == user2.id) {
                                        w6aVar.c(containsKey, true);
                                    }
                                }
                                d51 d51Var = ty4Var.a2;
                                if (d51Var != null) {
                                    d51Var.c(linkedHashMap.size(), true);
                                    d51Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            hl.u1(ty4Var.p2);
                            if (ty4Var.S1) {
                                t2b t2bVar = new t2b(ty4Var.getContext(), ty4Var.J0, user3, new iy4(ty4Var, (byte) 1));
                                if (!hl.P1()) {
                                    t2bVar.Y(ty4Var.i1);
                                }
                                t2bVar.show();
                                return;
                            } else if (jfc.b(user3.id)) {
                                b00.v(xd6.a0(null, null, 2131743389, ig3.s(user3.id)), new e31(ex0Var, ty4Var.J0), 2131624012, 36);
                                return;
                            } else {
                                qz4 qz4Var = new qz4(ty4Var.getContext(), ty4Var.a, user3.id, on0.d(on0.c(1, ty4Var.h2)), new jy4(ty4Var, (byte) 0));
                                long j = user3.id;
                                nj0 nj0Var = ty4Var.T1;
                                if (nj0Var != null && nj0Var.a(j)) {
                                    z = true;
                                }
                                qz4Var.b1(z);
                                qz4Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                h88 h88Var = (h88) hq7Var;
                qb6 qb6Var = (qb6) view;
                vb6 vb6Var = qb6Var.L;
                jw5 I = jw5.I((yfb) obj, new j63(), view);
                I.p(15, -1, xd6.a0(null, null, 2131748554, xd6.x(vb6Var.d, true)));
                I.k();
                I.b(2131232274, xd6.M0(2131747505, null), new f66((jgb) obj2, vb6Var, (byte) 6), false);
                I.l(2131232111, xd6.M0(2131751724, null), new f66(h88Var, qb6Var, (byte) 7), !vb6Var.e);
                I.l(2131232116, xd6.M0(2131751555, null), new f66(h88Var, vb6Var, (byte) 8), (h88Var.N == wec.h(h88Var.O).e() || h88Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((oy8) hq7Var).n0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                j5a j5aVar = (j5a) hq7Var;
                ngc ngcVar = (ngc) obj;
                j63 j63Var = (j63) obj2;
                if (view instanceof oia) {
                    a77 message = ((oia) view).getMessage();
                    if (message != null) {
                        yq3.q(j5aVar.a).v(j5aVar);
                        if (j5aVar.b2 != null) {
                            zc4.H(j5aVar.a).g(j5aVar.b2.F0());
                            j5aVar.b2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                j5aVar.b2 = message;
                                yq3.q(j5aVar.a).a(S0, message, j5aVar);
                                zc4.H(j5aVar.a).Y(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        j5aVar.a2.a(message);
                        j5a j5aVar2 = j5aVar.V1;
                        if (j5aVar2 != null) {
                            j5aVar2.dismiss();
                        }
                        j5aVar.dismiss();
                        return;
                    }
                    return;
                }
                acc G3 = j5aVar.j2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new j5a(j5aVar.getContext(), true, j5aVar, ngcVar, j63Var).show();
                        return;
                    } else if (i7 == 2) {
                        j5aVar.Z1.b();
                        return;
                    } else if (i7 == 3) {
                        j5aVar.d1();
                        return;
                    } else if (i7 == 4) {
                        j5aVar.c1();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ocb ocbVar = (ocb) hq7Var;
                Context context2 = (Context) obj2;
                ffb ffbVar = (ffb) obj;
                nu3 nu3Var = ocbVar.U1;
                nu3 nu3Var2 = ocbVar.T1;
                acc G4 = ocbVar.S1.G(i - 1);
                if (G4 != null) {
                    if (G4.H(mcb.class) && (webPage = ocbVar.b2) != null && !ocb.c1(webPage)) {
                        icb icbVar = new icb(context2, ocbVar.a);
                        m86 m86Var = new m86();
                        m86Var.c = nu3Var2.d.getText().toString();
                        if (ocbVar.h2) {
                            str = nu3Var.d.getText().toString();
                        }
                        m86Var.b = str;
                        TLRPC.WebPage webPage2 = ocbVar.b2;
                        m86Var.d = webPage2;
                        m86Var.e = ocbVar.j2;
                        m86Var.f = ocbVar.i2;
                        hl9 hl9Var = new hl9(ocbVar, (byte) 16);
                        icbVar.H = m86Var;
                        if (webPage2 != null && (webPage2.photo != null || a77.J4(webPage2.document))) {
                            i2 = 0;
                        }
                        a87 a87Var = icbVar.y;
                        a87Var.setVisibility(i2);
                        icbVar.f.b(icbVar.a, m86Var, false);
                        icbVar.x.a(!m86Var.f, false);
                        a87Var.a(!m86Var.e, false);
                        icbVar.I = hl9Var;
                        icbVar.e.setImageDrawable(new mi5(ffbVar, (byte) 6));
                        icbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof tob)) {
                        boolean z3 = !ocbVar.h2;
                        ocbVar.h2 = z3;
                        ((tob) view).setChecked(z3);
                        ocbVar.S1.O(true);
                        if (ocbVar.h2) {
                            nu3Var.requestFocus();
                            return;
                        } else {
                            nu3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ir(hq7 hq7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.d = context;
        this.c = obj;
    }
}
