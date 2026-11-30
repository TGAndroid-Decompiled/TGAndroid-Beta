package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ir implements z89 {
    public final byte a;
    public final ap7 b;
    public final Object c;
    public final Object d;

    public ir(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ap7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void e(int i, View view) {
        p5a p5aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        ap7 ap7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                or orVar = (or) ap7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                nr nrVar = (nr) view;
                i36 i36Var = (i36) orVar.f3.get(i);
                if (i36Var.e && !pdc.n()) {
                    eVar.showDialog(new an8(eVar, 10, true));
                    return;
                } else if (!bue.a(i36Var)) {
                    b66 b66Var = new b66(context);
                    b66Var.a = i;
                    orVar.g3.v0(b66Var);
                    bue.b(i36Var);
                    int i3 = nr.h;
                    nrVar.b(true, true);
                    for (int i4 = 0; i4 < orVar.getChildCount(); i4++) {
                        nr nrVar2 = (nr) orVar.getChildAt(i4);
                        if (nrVar2 != nrVar) {
                            nrVar2.b(false, true);
                        }
                    }
                    ep7.e().k(296, 5, i36Var);
                    return;
                } else {
                    return;
                }
            case 1:
                yx4 yx4Var = (yx4) ap7Var;
                LinkedHashMap linkedHashMap = yx4Var.Z1;
                wx4 wx4Var = (wx4) obj;
                ux4 ux4Var = (ux4) obj2;
                ex0 ex0Var = yx4Var.c;
                tac G = yx4Var.i2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        ij.l(yx4Var.getContext(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), null, new ox4(yx4Var, (byte) 2), new nx4(yx4Var, (byte) 3), false, false, yx4Var.J0).o1();
                        return;
                    } else if (wx4Var != null) {
                        if (G.H(vx4.class)) {
                            yx4Var.i1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            yx4Var.i1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            yx4Var.i1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (ux4Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                l99 l99Var = yx4Var.n1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    yx4Var.U1.getClass();
                                    if (size >= 10) {
                                        new e31(ex0Var, yx4Var.J0).Q(2131623982, 36, sc6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                for (int i5 = 0; i5 < yx4Var.i2.E.size(); i5++) {
                                    tac G2 = yx4Var.i2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < l99Var.getChildCount(); i6++) {
                                    View childAt = l99Var.getChildAt(i6);
                                    if ((childAt instanceof p5a) && (user = (p5aVar = (p5a) childAt).getUser()) != null && user.id == user2.id) {
                                        p5aVar.c(containsKey, true);
                                    }
                                }
                                d51 d51Var = yx4Var.a2;
                                if (d51Var != null) {
                                    d51Var.c(linkedHashMap.size(), true);
                                    d51Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            gl.u1(yx4Var.p2);
                            if (yx4Var.S1) {
                                n1b n1bVar = new n1b(yx4Var.getContext(), yx4Var.J0, user3, new nx4(yx4Var, (byte) 1));
                                if (!gl.P1()) {
                                    n1bVar.X(yx4Var.i1);
                                }
                                n1bVar.show();
                                return;
                            } else if (cec.b(user3.id)) {
                                b00.v(sc6.a0(null, null, 2131743389, fg3.s(user3.id)), new e31(ex0Var, yx4Var.J0), 2131624012, 36);
                                return;
                            } else {
                                vy4 vy4Var = new vy4(yx4Var.getContext(), yx4Var.a, user3.id, on0.d(on0.c(1, yx4Var.h2)), new ox4(yx4Var, (byte) 0));
                                long j = user3.id;
                                nj0 nj0Var = yx4Var.T1;
                                if (nj0Var != null && nj0Var.a(j)) {
                                    z = true;
                                }
                                vy4Var.b1(z);
                                vy4Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                a78 a78Var = (a78) ap7Var;
                la6 la6Var = (la6) view;
                qa6 qa6Var = la6Var.L;
                gv5 I = gv5.I((reb) obj, new g63(), view);
                I.p(15, -1, sc6.a0(null, null, 2131748554, sc6.x(qa6Var.d, true)));
                I.k();
                I.b(2131232274, sc6.M0(2131747505, null), new c76((cfb) obj2, qa6Var, (byte) 5), false);
                I.l(2131232111, sc6.M0(2131751724, null), new c76(a78Var, la6Var, (byte) 6), !qa6Var.e);
                I.l(2131232116, sc6.M0(2131751555, null), new c76(a78Var, qa6Var, (byte) 7), (a78Var.N == pdc.h(a78Var.O).e() || a78Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((fx8) ap7Var).m0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                c4a c4aVar = (c4a) ap7Var;
                gfc gfcVar = (gfc) obj;
                g63 g63Var = (g63) obj2;
                if (view instanceof iha) {
                    y57 message = ((iha) view).getMessage();
                    if (message != null) {
                        vq3.q(c4aVar.a).v(c4aVar);
                        if (c4aVar.b2 != null) {
                            tc4.H(c4aVar.a).g(c4aVar.b2.F0());
                            c4aVar.b2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                c4aVar.b2 = message;
                                vq3.q(c4aVar.a).a(S0, message, c4aVar);
                                tc4.H(c4aVar.a).Y(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        c4aVar.a2.a(message);
                        c4a c4aVar2 = c4aVar.V1;
                        if (c4aVar2 != null) {
                            c4aVar2.dismiss();
                        }
                        c4aVar.dismiss();
                        return;
                    }
                    return;
                }
                tac G3 = c4aVar.j2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new c4a(c4aVar.getContext(), true, c4aVar, gfcVar, g63Var).show();
                        return;
                    } else if (i7 == 2) {
                        c4aVar.Z1.b();
                        return;
                    } else if (i7 == 3) {
                        c4aVar.d1();
                        return;
                    } else if (i7 == 4) {
                        c4aVar.c1();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                hbb hbbVar = (hbb) ap7Var;
                Context context2 = (Context) obj2;
                ydb ydbVar = (ydb) obj;
                ju3 ju3Var = hbbVar.U1;
                ju3 ju3Var2 = hbbVar.T1;
                tac G4 = hbbVar.S1.G(i - 1);
                if (G4 != null) {
                    if (G4.H(fbb.class) && (webPage = hbbVar.b2) != null && !hbb.c1(webPage)) {
                        abb abbVar = new abb(context2, hbbVar.a);
                        j76 j76Var = new j76();
                        j76Var.c = ju3Var2.d.getText().toString();
                        if (hbbVar.h2) {
                            str = ju3Var.d.getText().toString();
                        }
                        j76Var.b = str;
                        TLRPC.WebPage webPage2 = hbbVar.b2;
                        j76Var.d = webPage2;
                        j76Var.e = hbbVar.j2;
                        j76Var.f = hbbVar.i2;
                        ak9 ak9Var = new ak9(hbbVar, (byte) 16);
                        abbVar.H = j76Var;
                        if (webPage2 != null && (webPage2.photo != null || y57.J4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        y67 y67Var = abbVar.y;
                        y67Var.setVisibility(i2);
                        abbVar.f.b(abbVar.a, j76Var, false);
                        abbVar.x.a(!j76Var.f, false);
                        y67Var.a(!j76Var.e, false);
                        abbVar.I = ak9Var;
                        abbVar.e.setImageDrawable(new ih5(ydbVar, (byte) 6));
                        abbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof lnb)) {
                        boolean z3 = !hbbVar.h2;
                        hbbVar.h2 = z3;
                        ((lnb) view).setChecked(z3);
                        hbbVar.S1.O(true);
                        if (hbbVar.h2) {
                            ju3Var.requestFocus();
                            return;
                        } else {
                            ju3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ir(ap7 ap7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ap7Var;
        this.d = context;
        this.c = obj;
    }
}
