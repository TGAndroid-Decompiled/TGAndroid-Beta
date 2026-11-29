package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class is implements i99 {
    public final byte a;
    public final kp7 b;
    public final Object c;
    public final Object d;

    public is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (kp7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        w5a w5aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        int i2 = 8;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        kp7 kp7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                os osVar = (os) kp7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                d46 d46Var = (d46) osVar.f3.get(i);
                if (d46Var.e && !aec.n()) {
                    eVar.showDialog(new jn8(eVar, 10, true));
                    return;
                } else if (!cve.a(d46Var)) {
                    w66 w66Var = new w66(context);
                    w66Var.a = i;
                    osVar.g3.v0(w66Var);
                    cve.b(d46Var);
                    int i3 = ns.h;
                    nsVar.b(true, true);
                    for (int i4 = 0; i4 < osVar.getChildCount(); i4++) {
                        ns nsVar2 = (ns) osVar.getChildAt(i4);
                        if (nsVar2 != nsVar) {
                            nsVar2.b(false, true);
                        }
                    }
                    op7.e().k(296, 5, d46Var);
                    return;
                } else {
                    return;
                }
            case 1:
                uy4 uy4Var = (uy4) kp7Var;
                LinkedHashMap linkedHashMap = uy4Var.Z1;
                sy4 sy4Var = (sy4) obj;
                qy4 qy4Var = (qy4) obj2;
                dy0 dy0Var = uy4Var.c;
                ebc G = uy4Var.i2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        jk.l(uy4Var.getContext(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), null, new ky4(uy4Var, (byte) 2), new jy4(uy4Var, (byte) 3), false, false, uy4Var.J0).p1();
                        return;
                    } else if (sy4Var != null) {
                        if (G.H(ry4.class)) {
                            uy4Var.i1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            uy4Var.i1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            uy4Var.i1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (qy4Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                u99 u99Var = uy4Var.n1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    uy4Var.U1.getClass();
                                    if (size >= 10) {
                                        new d41(dy0Var, uy4Var.J0).Q(2131623982, 36, nd6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            dy0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < uy4Var.i2.E.size(); i5++) {
                                    ebc G2 = uy4Var.i2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < u99Var.getChildCount(); i6++) {
                                    View childAt = u99Var.getChildAt(i6);
                                    if ((childAt instanceof w5a) && (user = (w5aVar = (w5a) childAt).getUser()) != null && user.id == user2.id) {
                                        w5aVar.c(containsKey, true);
                                    }
                                }
                                c61 c61Var = uy4Var.a2;
                                if (c61Var != null) {
                                    c61Var.c(linkedHashMap.size(), true);
                                    c61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            hm.t1(uy4Var.p2);
                            if (uy4Var.S1) {
                                t1b t1bVar = new t1b(uy4Var.getContext(), uy4Var.J0, user3, new jy4(uy4Var, (byte) 1));
                                if (!hm.O1()) {
                                    t1bVar.Y(uy4Var.i1);
                                }
                                t1bVar.show();
                                return;
                            } else if (nec.b(user3.id)) {
                                b10.v(nd6.a0(null, null, 2131743365, fh3.s(user3.id)), new d41(dy0Var, uy4Var.J0), 2131624012, 36);
                                return;
                            } else {
                                rz4 rz4Var = new rz4(uy4Var.getContext(), uy4Var.a, user3.id, oo0.d(oo0.c(1, uy4Var.h2)), new ky4(uy4Var, (byte) 0));
                                long j = user3.id;
                                nk0 nk0Var = uy4Var.T1;
                                if (nk0Var != null && nk0Var.a(j)) {
                                    z = true;
                                }
                                rz4Var.b1(z);
                                rz4Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                k78 k78Var = (k78) kp7Var;
                hb6 hb6Var = (hb6) view;
                mb6 mb6Var = hb6Var.L;
                bw5 G3 = bw5.G((afb) obj, new f73(), view);
                G3.o(15, -1, nd6.a0(null, null, 2131748530, nd6.x(mb6Var.d, true)));
                G3.j();
                G3.b(2131232272, nd6.M0(2131747481, null), new x56((lfb) obj2, mb6Var, (byte) 6), false);
                G3.k(2131232109, nd6.M0(2131751700, null), new x56(k78Var, hb6Var, (byte) 7), !mb6Var.e);
                G3.k(2131232114, nd6.M0(2131751531, null), new x56(k78Var, mb6Var, (byte) 8), (k78Var.N == aec.h(k78Var.O).e() || k78Var.e()) ? true : true);
                G3.a0();
                return;
            case 3:
                ((px8) kp7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                k4a k4aVar = (k4a) kp7Var;
                rfc rfcVar = (rfc) obj;
                f73 f73Var = (f73) obj2;
                if (view instanceof pha) {
                    s67 message = ((pha) view).getMessage();
                    if (message != null) {
                        sr3.q(k4aVar.a).v(k4aVar);
                        if (k4aVar.b2 != null) {
                            ad4.G(k4aVar.a).f(k4aVar.b2.F0());
                            k4aVar.b2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                k4aVar.b2 = message;
                                sr3.q(k4aVar.a).a(S0, message, k4aVar);
                                ad4.G(k4aVar.a).X(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        k4aVar.a2.a(message);
                        k4a k4aVar2 = k4aVar.V1;
                        if (k4aVar2 != null) {
                            k4aVar2.dismiss();
                        }
                        k4aVar.dismiss();
                        return;
                    }
                    return;
                }
                ebc G4 = k4aVar.j2.G(i - 1);
                if (G4 != null) {
                    int i7 = G4.d;
                    if (i7 == 1) {
                        new k4a(k4aVar.getContext(), true, k4aVar, rfcVar, f73Var).show();
                        return;
                    } else if (i7 == 2) {
                        k4aVar.Z1.b();
                        return;
                    } else if (i7 == 3) {
                        k4aVar.d1();
                        return;
                    } else if (i7 == 4) {
                        k4aVar.c1();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                pbb pbbVar = (pbb) kp7Var;
                Context context2 = (Context) obj2;
                heb hebVar = (heb) obj;
                iv3 iv3Var = pbbVar.U1;
                iv3 iv3Var2 = pbbVar.T1;
                ebc G5 = pbbVar.S1.G(i - 1);
                if (G5 != null) {
                    if (G5.H(nbb.class) && (webPage = pbbVar.b2) != null && !pbb.c1(webPage)) {
                        ibb ibbVar = new ibb(context2, pbbVar.a);
                        e86 e86Var = new e86();
                        e86Var.c = iv3Var2.d.getText().toString();
                        if (pbbVar.h2) {
                            str = iv3Var.d.getText().toString();
                        }
                        e86Var.b = str;
                        TLRPC.WebPage webPage2 = pbbVar.b2;
                        e86Var.d = webPage2;
                        e86Var.e = pbbVar.j2;
                        e86Var.f = pbbVar.i2;
                        kk9 kk9Var = new kk9(pbbVar, (byte) 16);
                        ibbVar.H = e86Var;
                        if (webPage2 != null && (webPage2.photo != null || s67.J4(webPage2.document))) {
                            i2 = 0;
                        }
                        s77 s77Var = ibbVar.y;
                        s77Var.setVisibility(i2);
                        ibbVar.f.b(ibbVar.a, e86Var, false);
                        ibbVar.x.a(!e86Var.f, false);
                        s77Var.a(!e86Var.e, false);
                        ibbVar.I = kk9Var;
                        ibbVar.e.setImageDrawable(new di5(hebVar, (byte) 6));
                        ibbVar.show();
                        return;
                    } else if (G5.d == 2 && (view instanceof xnb)) {
                        boolean z3 = !pbbVar.h2;
                        pbbVar.h2 = z3;
                        ((xnb) view).setChecked(z3);
                        pbbVar.S1.O(true);
                        if (pbbVar.h2) {
                            iv3Var.requestFocus();
                            return;
                        } else {
                            iv3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public is(kp7 kp7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = kp7Var;
        this.d = context;
        this.c = obj;
    }
}
