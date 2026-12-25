package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kt implements in9 {
    public final byte a;
    public final r28 b;
    public final Object c;
    public final Object d;

    public kt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (r28) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        qka qkaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        r28 r28Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                qt qtVar = (qt) r28Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                pt ptVar = (pt) view;
                if6 if6Var = (if6) qtVar.i3.get(i);
                if (if6Var.e && !yuc.n()) {
                    eVar.showDialog(new a19(eVar, 10, true));
                    return;
                } else if (!dff.a(if6Var)) {
                    ci6 ci6Var = new ci6(context);
                    ci6Var.a = i;
                    qtVar.j3.v0(ci6Var);
                    dff.b(if6Var);
                    int i3 = pt.h;
                    ptVar.b(true, true);
                    for (int i4 = 0; i4 < qtVar.getChildCount(); i4++) {
                        pt ptVar2 = (pt) qtVar.getChildAt(i4);
                        if (ptVar2 != ptVar) {
                            ptVar2.b(false, true);
                        }
                    }
                    v28.e().k(302, 5, if6Var);
                    return;
                } else {
                    return;
                }
            case 1:
                e85 e85Var = (e85) r28Var;
                LinkedHashMap linkedHashMap = e85Var.Y1;
                c85 c85Var = (c85) obj;
                a85 a85Var = (a85) obj2;
                yz0 yz0Var = e85Var.c;
                yrc G = e85Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        el.l(e85Var.getContext(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), null, new u75(e85Var, (byte) 2), new t75(e85Var, (byte) 3), false, false, e85Var.K0).v1();
                        return;
                    } else if (c85Var != null) {
                        if (G.J(b85.class)) {
                            e85Var.e1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            e85Var.e1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            e85Var.e1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (a85Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                un9 un9Var = e85Var.m1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    e85Var.T1.getClass();
                                    if (size >= 10) {
                                        new b61(yz0Var, e85Var.K0).Q(2131623982, 36, uo6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            yz0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < e85Var.h2.H.size(); i5++) {
                                    yrc G2 = e85Var.h2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < un9Var.getChildCount(); i6++) {
                                    View childAt = un9Var.getChildAt(i6);
                                    if ((childAt instanceof qka) && (user = (qkaVar = (qka) childAt).getUser()) != null && user.id == user2.id) {
                                        qkaVar.c(containsKey, true);
                                    }
                                }
                                d81 d81Var = e85Var.Z1;
                                if (d81Var != null) {
                                    d81Var.c(linkedHashMap.size(), true);
                                    d81Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            cn.x1(e85Var.o2);
                            if (e85Var.R1) {
                                ohb ohbVar = new ohb(e85Var.getContext(), e85Var.K0, user3, new t75(e85Var, (byte) 1));
                                if (!cn.S1()) {
                                    ohbVar.U(e85Var.i1);
                                }
                                ohbVar.show();
                                return;
                            } else if (lvc.b(user3.id)) {
                                y50.w(uo6.a0(null, null, 2131743191, im3.s(user3.id)), new b61(yz0Var, e85Var.K0), 2131624012, 36);
                                return;
                            } else {
                                b95 b95Var = new b95(e85Var.getContext(), e85Var.a, user3.id, mq0.d(mq0.c(1, e85Var.g2)), new u75(e85Var, (byte) 0));
                                long j = user3.id;
                                im0 im0Var = e85Var.S1;
                                if (im0Var != null && im0Var.a(j)) {
                                    z = true;
                                }
                                b95Var.W0(z);
                                b95Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                yk8 yk8Var = (yk8) r28Var;
                nm6 nm6Var = (nm6) view;
                sm6 sm6Var = nm6Var.O;
                d76 I = d76.I((cvb) obj, new ab3(), view);
                I.p(15, -1, uo6.a0(null, null, 2131748447, uo6.x(sm6Var.d, true)));
                I.k();
                I.b(2131232281, uo6.M0(2131747351, null), new mc6((nvb) obj2, sm6Var, (byte) 19), false);
                I.l(2131232118, uo6.M0(2131751690, null), new mc6(yk8Var, nm6Var, (byte) 20), !sm6Var.e);
                I.l(2131232123, uo6.M0(2131751521, null), new mc6(yk8Var, sm6Var, (byte) 21), (yk8Var.Q == yuc.h(yk8Var.R).e() || yk8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((sb9) r28Var).w0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                cja cjaVar = (cja) r28Var;
                cxc cxcVar = (cxc) obj;
                ab3 ab3Var = (ab3) obj2;
                if (view instanceof vwa) {
                    qh7 message = ((vwa) view).getMessage();
                    if (message != null) {
                        gx3.q(cjaVar.a).v(cjaVar);
                        if (cjaVar.a2 != null) {
                            mk4.I(cjaVar.a).g(cjaVar.a2.I0());
                            cjaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                cjaVar.a2 = message;
                                gx3.q(cjaVar.a).a(W0, message, cjaVar);
                                mk4.I(cjaVar.a).a0(message.I0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        cjaVar.Z1.a(message);
                        cja cjaVar2 = cjaVar.U1;
                        if (cjaVar2 != null) {
                            cjaVar2.dismiss();
                        }
                        cjaVar.dismiss();
                        return;
                    }
                    return;
                }
                yrc G3 = cjaVar.i2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new cja(cjaVar.getContext(), true, cjaVar, cxcVar, ab3Var).show();
                        return;
                    } else if (i7 == 2) {
                        cjaVar.Y1.b();
                        return;
                    } else if (i7 == 3) {
                        cjaVar.Y0();
                        return;
                    } else if (i7 == 4) {
                        cjaVar.X0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                srb srbVar = (srb) r28Var;
                Context context2 = (Context) obj2;
                jub jubVar = (jub) obj;
                t04 t04Var = srbVar.T1;
                t04 t04Var2 = srbVar.S1;
                yrc G4 = srbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(qrb.class) && (webPage = srbVar.a2) != null && !srb.X0(webPage)) {
                        mrb mrbVar = new mrb(context2, srbVar.a);
                        kj6 kj6Var = new kj6();
                        kj6Var.c = t04Var2.d.getText().toString();
                        if (srbVar.g2) {
                            str = t04Var.d.getText().toString();
                        }
                        kj6Var.b = str;
                        TLRPC.WebPage webPage2 = srbVar.a2;
                        kj6Var.d = webPage2;
                        kj6Var.e = srbVar.i2;
                        kj6Var.f = srbVar.h2;
                        yw9 yw9Var = new yw9(srbVar, (byte) 20);
                        mrbVar.K = kj6Var;
                        if (webPage2 != null && (webPage2.photo != null || qh7.W4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        ri7 ri7Var = mrbVar.y;
                        ri7Var.setVisibility(i2);
                        mrbVar.f.b(mrbVar.a, kj6Var, false);
                        mrbVar.x.a(!kj6Var.f, false);
                        ri7Var.a(!kj6Var.e, false);
                        mrbVar.L = yw9Var;
                        mrbVar.e.setImageDrawable(new rs5(jubVar, (byte) 7));
                        mrbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof a4c)) {
                        boolean z3 = !srbVar.g2;
                        srbVar.g2 = z3;
                        ((a4c) view).setChecked(z3);
                        srbVar.R1.O(true);
                        if (srbVar.g2) {
                            t04Var.requestFocus();
                            return;
                        } else {
                            t04Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public kt(r28 r28Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = r28Var;
        this.d = context;
        this.c = obj;
    }
}
