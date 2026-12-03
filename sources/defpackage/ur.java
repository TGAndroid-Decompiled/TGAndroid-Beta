package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ur implements zb9 {
    public final byte a;
    public final zr7 b;
    public final Object c;
    public final Object d;

    public ur(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (zr7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void c(int i, View view) {
        o8a o8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        zr7 zr7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                as asVar = (as) zr7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zr zrVar = (zr) view;
                c66 c66Var = (c66) asVar.f3.get(i);
                if (c66Var.e && !xgc.n()) {
                    eVar.showDialog(new cq8(eVar, 10, true));
                    return;
                } else if (!rye.a(c66Var)) {
                    v86 v86Var = new v86(context);
                    v86Var.a = i;
                    asVar.g3.v0(v86Var);
                    rye.b(c66Var);
                    int i3 = zr.h;
                    zrVar.b(true, true);
                    for (int i4 = 0; i4 < asVar.getChildCount(); i4++) {
                        zr zrVar2 = (zr) asVar.getChildAt(i4);
                        if (zrVar2 != zrVar) {
                            zrVar2.b(false, true);
                        }
                    }
                    ds7.e().k(296, 5, c66Var);
                    return;
                } else {
                    return;
                }
            case 1:
                j05 j05Var = (j05) zr7Var;
                LinkedHashMap linkedHashMap = j05Var.V1;
                h05 h05Var = (h05) obj;
                f05 f05Var = (f05) obj2;
                by0 by0Var = j05Var.c;
                bec G = j05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        qj.l(j05Var.getContext(), of6.M0(2131751195, null), of6.M0(2131751200, null), null, new zz4(j05Var, (byte) 2), new yz4(j05Var, (byte) 3), false, false, j05Var.H0).W0();
                        return;
                    } else if (h05Var != null) {
                        if (G.I(g05.class)) {
                            j05Var.c1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            j05Var.c1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            j05Var.c1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (f05Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                lc9 lc9Var = j05Var.j1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    j05Var.Q1.getClass();
                                    if (size >= 10) {
                                        new b41(by0Var, j05Var.H0).Q(2131623982, 36, of6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            by0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < j05Var.e2.E.size(); i5++) {
                                    bec G2 = j05Var.e2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < lc9Var.getChildCount(); i6++) {
                                    View childAt = lc9Var.getChildAt(i6);
                                    if ((childAt instanceof o8a) && (user = (o8aVar = (o8a) childAt).getUser()) != null && user.id == user2.id) {
                                        o8aVar.c(containsKey, true);
                                    }
                                }
                                a61 a61Var = j05Var.W1;
                                if (a61Var != null) {
                                    a61Var.c(linkedHashMap.size(), true);
                                    a61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            ol.u1(j05Var.l2);
                            if (j05Var.O1) {
                                q4b q4bVar = new q4b(j05Var.getContext(), j05Var.H0, user3, new yz4(j05Var, (byte) 1));
                                if (!ol.P1()) {
                                    q4bVar.U(j05Var.f1);
                                }
                                q4bVar.show();
                                return;
                            } else if (lhc.b(user3.id)) {
                                z00.v(of6.a0(null, null, 2131743383, uh3.s(user3.id)), new b41(by0Var, j05Var.H0), 2131624012, 36);
                                return;
                            } else {
                                g15 g15Var = new g15(j05Var.getContext(), j05Var.a, user3.id, lo0.d(lo0.c(1, j05Var.d2)), new zz4(j05Var, (byte) 0));
                                long j = user3.id;
                                lk0 lk0Var = j05Var.P1;
                                if (lk0Var != null && lk0Var.a(j)) {
                                    z = true;
                                }
                                g15Var.V0(z);
                                g15Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                aa8 aa8Var = (aa8) zr7Var;
                hd6 hd6Var = (hd6) view;
                md6 md6Var = hd6Var.L;
                by5 I = by5.I((vhb) obj, new w73(), view);
                I.p(15, -1, of6.a0(null, null, 2131748551, of6.x(md6Var.d, true)));
                I.k();
                I.b(2131232274, of6.M0(2131747500, null), new w96((gib) obj2, md6Var, (byte) 5), false);
                I.l(2131232111, of6.M0(2131751724, null), new w96(aa8Var, hd6Var, (byte) 6), !md6Var.e);
                I.l(2131232116, of6.M0(2131751555, null), new w96(aa8Var, md6Var, (byte) 7), (aa8Var.N == xgc.h(aa8Var.O).e() || aa8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((i09) zr7Var).o0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                b7a b7aVar = (b7a) zr7Var;
                pic picVar = (pic) obj;
                w73 w73Var = (w73) obj2;
                if (view instanceof jka) {
                    s87 message = ((jka) view).getMessage();
                    if (message != null) {
                        ms3.q(b7aVar.a).v(b7aVar);
                        if (b7aVar.X1 != null) {
                            pe4.H(b7aVar.a).g(b7aVar.X1.F0());
                            b7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                b7aVar.X1 = message;
                                ms3.q(b7aVar.a).a(S0, message, b7aVar);
                                pe4.H(b7aVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        b7aVar.W1.a(message);
                        b7a b7aVar2 = b7aVar.R1;
                        if (b7aVar2 != null) {
                            b7aVar2.dismiss();
                        }
                        b7aVar.dismiss();
                        return;
                    }
                    return;
                }
                bec G3 = b7aVar.f2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new b7a(b7aVar.getContext(), true, b7aVar, picVar, w73Var).show();
                        return;
                    } else if (i7 == 2) {
                        b7aVar.V1.b();
                        return;
                    } else if (i7 == 3) {
                        b7aVar.X0();
                        return;
                    } else if (i7 == 4) {
                        b7aVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                leb lebVar = (leb) zr7Var;
                Context context2 = (Context) obj2;
                chb chbVar = (chb) obj;
                bw3 bw3Var = lebVar.Q1;
                bw3 bw3Var2 = lebVar.P1;
                bec G4 = lebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(jeb.class) && (webPage = lebVar.X1) != null && !leb.W0(webPage)) {
                        eeb eebVar = new eeb(context2, lebVar.a);
                        da6 da6Var = new da6();
                        da6Var.c = bw3Var2.d.getText().toString();
                        if (lebVar.d2) {
                            str = bw3Var.d.getText().toString();
                        }
                        da6Var.b = str;
                        TLRPC.WebPage webPage2 = lebVar.X1;
                        da6Var.d = webPage2;
                        da6Var.e = lebVar.f2;
                        da6Var.f = lebVar.e2;
                        an9 an9Var = new an9(lebVar, (byte) 16);
                        eebVar.H = da6Var;
                        if (webPage2 != null && (webPage2.photo != null || s87.J4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        t97 t97Var = eebVar.y;
                        t97Var.setVisibility(i2);
                        eebVar.f.b(eebVar.a, da6Var, false);
                        eebVar.x.a(!da6Var.f, false);
                        t97Var.a(!da6Var.e, false);
                        eebVar.I = an9Var;
                        eebVar.e.setImageDrawable(new dk5(chbVar, (byte) 6));
                        eebVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof tqb)) {
                        boolean z3 = !lebVar.d2;
                        lebVar.d2 = z3;
                        ((tqb) view).setChecked(z3);
                        lebVar.O1.O(true);
                        if (lebVar.d2) {
                            bw3Var.requestFocus();
                            return;
                        } else {
                            bw3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public ur(zr7 zr7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = zr7Var;
        this.d = context;
        this.c = obj;
    }
}
