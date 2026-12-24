package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class is implements ph9 {
    public final byte a;
    public final tw7 b;
    public final Object c;
    public final Object d;

    public is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (tw7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void e(int i, View view) {
        aea aeaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        tw7 tw7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                os osVar = (os) tw7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                k96 k96Var = (k96) osVar.f3.get(i);
                if (k96Var.e && !znc.n()) {
                    eVar.showDialog(new lv8(eVar, 10, true));
                    return;
                } else if (!m6f.a(k96Var)) {
                    dc6 dc6Var = new dc6(context);
                    dc6Var.a = i;
                    osVar.g3.v0(dc6Var);
                    m6f.b(k96Var);
                    int i3 = ns.h;
                    nsVar.b(true, true);
                    for (int i4 = 0; i4 < osVar.getChildCount(); i4++) {
                        ns nsVar2 = (ns) osVar.getChildAt(i4);
                        if (nsVar2 != nsVar) {
                            nsVar2.b(false, true);
                        }
                    }
                    xw7.e().k(301, 5, k96Var);
                    return;
                } else {
                    return;
                }
            case 1:
                e35 e35Var = (e35) tw7Var;
                LinkedHashMap linkedHashMap = e35Var.V1;
                c35 c35Var = (c35) obj;
                a35 a35Var = (a35) obj2;
                iy0 iy0Var = e35Var.c;
                ykc G = e35Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        dk.l(e35Var.getContext(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), null, new v25(e35Var, (byte) 2), new u25(e35Var, (byte) 3), false, false, e35Var.H0).i1();
                        return;
                    } else if (c35Var != null) {
                        if (G.J(b35.class)) {
                            e35Var.e1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            e35Var.e1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            e35Var.e1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (a35Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                bi9 bi9Var = e35Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    e35Var.Q1.getClass();
                                    if (size >= 10) {
                                        new j41(iy0Var, e35Var.H0).Q(2131623982, 36, wi6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            iy0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < e35Var.e2.E.size(); i5++) {
                                    ykc G2 = e35Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < bi9Var.getChildCount(); i6++) {
                                    View childAt = bi9Var.getChildAt(i6);
                                    if ((childAt instanceof aea) && (user = (aeaVar = (aea) childAt).getUser()) != null && user.id == user2.id) {
                                        aeaVar.c(containsKey, true);
                                    }
                                }
                                l61 l61Var = e35Var.W1;
                                if (l61Var != null) {
                                    l61Var.c(linkedHashMap.size(), true);
                                    l61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            bm.x1(e35Var.l2);
                            if (e35Var.O1) {
                                qab qabVar = new qab(e35Var.getContext(), e35Var.H0, user3, new u25(e35Var, (byte) 1));
                                if (!bm.S1()) {
                                    qabVar.U(e35Var.f1);
                                }
                                qabVar.show();
                                return;
                            } else if (moc.b(user3.id)) {
                                o40.w(wi6.a0(null, null, 2131743219, qi3.s(user3.id)), new j41(iy0Var, e35Var.H0), 2131624012, 36);
                                return;
                            } else {
                                a45 a45Var = new a45(e35Var.getContext(), e35Var.a, user3.id, vo0.d(vo0.c(1, e35Var.d2)), new v25(e35Var, (byte) 0));
                                long j = user3.id;
                                wk0 wk0Var = e35Var.P1;
                                if (wk0Var != null && wk0Var.a(j)) {
                                    z = true;
                                }
                                a45Var.W0(z);
                                a45Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                kf8 kf8Var = (kf8) tw7Var;
                pg6 pg6Var = (pg6) view;
                ug6 ug6Var = pg6Var.L;
                g16 I = g16.I((fob) obj, new n83(), view);
                I.p(15, -1, wi6.a0(null, null, 2131748477, wi6.x(ug6Var.d, true)));
                I.k();
                I.b(2131232280, wi6.M0(2131747379, null), new n86((qob) obj2, ug6Var, (byte) 11), false);
                I.l(2131232117, wi6.M0(2131751723, null), new n86(kf8Var, pg6Var, (byte) 12), !ug6Var.e);
                I.l(2131232122, wi6.M0(2131751554, null), new n86(kf8Var, ug6Var, (byte) 13), (kf8Var.N == znc.h(kf8Var.O).e() || kf8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((b69) tw7Var).p0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                oca ocaVar = (oca) tw7Var;
                cqc cqcVar = (cqc) obj;
                n83 n83Var = (n83) obj2;
                if (view instanceof fqa) {
                    fc7 message = ((fqa) view).getMessage();
                    if (message != null) {
                        ot3.q(ocaVar.a).v(ocaVar);
                        if (ocaVar.X1 != null) {
                            uf4.I(ocaVar.a).g(ocaVar.X1.I0());
                            ocaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                ocaVar.X1 = message;
                                ot3.q(ocaVar.a).a(W0, message, ocaVar);
                                uf4.I(ocaVar.a).a0(message.I0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        ocaVar.W1.a(message);
                        oca ocaVar2 = ocaVar.R1;
                        if (ocaVar2 != null) {
                            ocaVar2.dismiss();
                        }
                        ocaVar.dismiss();
                        return;
                    }
                    return;
                }
                ykc G3 = ocaVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new oca(ocaVar.getContext(), true, ocaVar, cqcVar, n83Var).show();
                        return;
                    } else if (i7 == 2) {
                        ocaVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        ocaVar.Y0();
                        return;
                    } else if (i7 == 4) {
                        ocaVar.X0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                vkb vkbVar = (vkb) tw7Var;
                Context context2 = (Context) obj2;
                nnb nnbVar = (nnb) obj;
                bx3 bx3Var = vkbVar.Q1;
                bx3 bx3Var2 = vkbVar.P1;
                ykc G4 = vkbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(tkb.class) && (webPage = vkbVar.X1) != null && !vkb.X0(webPage)) {
                        pkb pkbVar = new pkb(context2, vkbVar.a);
                        ld6 ld6Var = new ld6();
                        ld6Var.c = bx3Var2.d.getText().toString();
                        if (vkbVar.d2) {
                            str = bx3Var.d.getText().toString();
                        }
                        ld6Var.b = str;
                        TLRPC.WebPage webPage2 = vkbVar.X1;
                        ld6Var.d = webPage2;
                        ld6Var.e = vkbVar.f2;
                        ld6Var.f = vkbVar.e2;
                        gr9 gr9Var = new gr9(vkbVar, (byte) 21);
                        pkbVar.H = ld6Var;
                        if (webPage2 != null && (webPage2.photo != null || fc7.U4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        gd7 gd7Var = pkbVar.y;
                        gd7Var.setVisibility(i2);
                        pkbVar.f.b(pkbVar.a, ld6Var, false);
                        pkbVar.x.a(!ld6Var.f, false);
                        gd7Var.a(!ld6Var.e, false);
                        pkbVar.I = gr9Var;
                        pkbVar.e.setImageDrawable(new hn5(nnbVar, (byte) 7));
                        pkbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof kxb)) {
                        boolean z3 = !vkbVar.d2;
                        vkbVar.d2 = z3;
                        ((kxb) view).setChecked(z3);
                        vkbVar.O1.O(true);
                        if (vkbVar.d2) {
                            bx3Var.requestFocus();
                            return;
                        } else {
                            bx3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public is(tw7 tw7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.d = context;
        this.c = obj;
    }
}
