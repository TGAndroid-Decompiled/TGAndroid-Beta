package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class js implements pm9 {
    public final byte a;
    public final r18 b;
    public final Object c;
    public final Object d;

    public js(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (r18) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void d(int i, View view) {
        yja yjaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        r18 r18Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                ps psVar = (ps) r18Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                os osVar = (os) view;
                ce6 ce6Var = (ce6) psVar.j3.get(i);
                if (ce6Var.e && !ztc.n()) {
                    eVar.showDialog(new m09(eVar, 10, true));
                    return;
                } else if (!ydf.a(ce6Var)) {
                    vg6 vg6Var = new vg6(context);
                    vg6Var.a = i;
                    psVar.k3.v0(vg6Var);
                    ydf.b(ce6Var);
                    int i3 = os.h;
                    osVar.b(true, true);
                    for (int i4 = 0; i4 < psVar.getChildCount(); i4++) {
                        os osVar2 = (os) psVar.getChildAt(i4);
                        if (osVar2 != osVar) {
                            osVar2.b(false, true);
                        }
                    }
                    v18.e().k(298, 5, ce6Var);
                    return;
                } else {
                    return;
                }
            case 1:
                y65 y65Var = (y65) r18Var;
                LinkedHashMap linkedHashMap = y65Var.Y1;
                w65 w65Var = (w65) obj;
                u65 u65Var = (u65) obj2;
                az0 az0Var = y65Var.c;
                zqc G = y65Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        ek.l(y65Var.getContext(), on6.M0(2131751197, null), on6.M0(2131751202, null), null, new o65(y65Var, (byte) 2), new n65(y65Var, (byte) 3), false, false, y65Var.K0).m1();
                        return;
                    } else if (w65Var != null) {
                        if (G.J(v65.class)) {
                            y65Var.d1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof TLRPC.User) {
                            y65Var.d1(((TLRPC.User) obj3).id);
                            return;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            y65Var.d1(-((TLRPC.Chat) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof TLRPC.User) {
                            if (u65Var != null) {
                                TLRPC.User user2 = (TLRPC.User) obj4;
                                bn9 bn9Var = y65Var.m1;
                                if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                    int size = linkedHashMap.size();
                                    y65Var.T1.getClass();
                                    if (size >= 10) {
                                        new d51(az0Var, y65Var.K0).Q(2131623982, 36, on6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            az0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(user2.id), user2);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                for (int i5 = 0; i5 < y65Var.h2.H.size(); i5++) {
                                    zqc G2 = y65Var.h2.G(i5);
                                    if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < bn9Var.getChildCount(); i6++) {
                                    View childAt = bn9Var.getChildAt(i6);
                                    if ((childAt instanceof yja) && (user = (yjaVar = (yja) childAt).getUser()) != null && user.id == user2.id) {
                                        yjaVar.c(containsKey, true);
                                    }
                                }
                                f71 f71Var = y65Var.Z1;
                                if (f71Var != null) {
                                    f71Var.c(linkedHashMap.size(), true);
                                    f71Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            TLRPC.User user3 = (TLRPC.User) obj4;
                            cm.w1(y65Var.o2);
                            if (y65Var.R1) {
                                qgb qgbVar = new qgb(y65Var.getContext(), y65Var.K0, user3, new n65(y65Var, (byte) 1));
                                if (!cm.R1()) {
                                    qgbVar.T(y65Var.i1);
                                }
                                qgbVar.show();
                                return;
                            } else if (muc.b(user3.id)) {
                                y40.w(on6.a0(null, null, 2131743264, gl3.s(user3.id)), new d51(az0Var, y65Var.K0), 2131624012, 36);
                                return;
                            } else {
                                u75 u75Var = new u75(y65Var.getContext(), y65Var.a, user3.id, np0.d(np0.c(1, y65Var.g2)), new o65(y65Var, (byte) 0));
                                long j = user3.id;
                                il0 il0Var = y65Var.S1;
                                if (il0Var != null && il0Var.a(j)) {
                                    z = true;
                                }
                                u75Var.V0(z);
                                u75Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                mk8 mk8Var = (mk8) r18Var;
                hl6 hl6Var = (hl6) view;
                ml6 ml6Var = hl6Var.O;
                y56 I = y56.I((ztb) obj, new y93(), view);
                I.p(15, -1, on6.a0(null, null, 2131748490, on6.x(ml6Var.d, true)));
                I.k();
                I.b(2131232280, on6.M0(2131747392, null), new xb6((kub) obj2, ml6Var, (byte) 17), false);
                I.l(2131232117, on6.M0(2131751726, null), new xb6(mk8Var, hl6Var, (byte) 18), !ml6Var.e);
                I.l(2131232122, on6.M0(2131751557, null), new xb6(mk8Var, ml6Var, (byte) 19), (mk8Var.Q == ztc.h(mk8Var.R).e() || mk8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((za9) r18Var).v0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                mia miaVar = (mia) r18Var;
                yvc yvcVar = (yvc) obj;
                y93 y93Var = (y93) obj2;
                if (view instanceof fwa) {
                    ug7 message = ((fwa) view).getMessage();
                    if (message != null) {
                        bw3.q(miaVar.a).v(miaVar);
                        if (miaVar.a2 != null) {
                            kj4.H(miaVar.a).g(miaVar.a2.F0());
                            miaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                miaVar.a2 = message;
                                bw3.q(miaVar.a).a(T0, message, miaVar);
                                kj4.H(miaVar.a).Z(message.F0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        miaVar.Z1.a(message);
                        mia miaVar2 = miaVar.U1;
                        if (miaVar2 != null) {
                            miaVar2.dismiss();
                        }
                        miaVar.dismiss();
                        return;
                    }
                    return;
                }
                zqc G3 = miaVar.i2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new mia(miaVar.getContext(), true, miaVar, yvcVar, y93Var).show();
                        return;
                    } else if (i7 == 2) {
                        miaVar.Y1.b();
                        return;
                    } else if (i7 == 3) {
                        miaVar.X0();
                        return;
                    } else if (i7 == 4) {
                        miaVar.W0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                oqb oqbVar = (oqb) r18Var;
                Context context2 = (Context) obj2;
                gtb gtbVar = (gtb) obj;
                nz3 nz3Var = oqbVar.T1;
                nz3 nz3Var2 = oqbVar.S1;
                zqc G4 = oqbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(mqb.class) && (webPage = oqbVar.a2) != null && !oqb.W0(webPage)) {
                        iqb iqbVar = new iqb(context2, oqbVar.a);
                        di6 di6Var = new di6();
                        di6Var.c = nz3Var2.d.getText().toString();
                        if (oqbVar.g2) {
                            str = nz3Var.d.getText().toString();
                        }
                        di6Var.b = str;
                        TLRPC.WebPage webPage2 = oqbVar.a2;
                        di6Var.d = webPage2;
                        di6Var.e = oqbVar.i2;
                        di6Var.f = oqbVar.h2;
                        nx9 nx9Var = new nx9(oqbVar, (byte) 17);
                        iqbVar.K = di6Var;
                        if (webPage2 != null && (webPage2.photo != null || ug7.P4(webPage2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        uh7 uh7Var = iqbVar.y;
                        uh7Var.setVisibility(i2);
                        iqbVar.f.b(iqbVar.a, di6Var, false);
                        iqbVar.x.a(!di6Var.f, false);
                        uh7Var.a(!di6Var.e, false);
                        iqbVar.L = nx9Var;
                        iqbVar.e.setImageDrawable(new or5(gtbVar, (byte) 7));
                        iqbVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof f3c)) {
                        boolean z3 = !oqbVar.g2;
                        oqbVar.g2 = z3;
                        ((f3c) view).setChecked(z3);
                        oqbVar.R1.O(true);
                        if (oqbVar.g2) {
                            nz3Var.requestFocus();
                            return;
                        } else {
                            nz3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public js(r18 r18Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = r18Var;
        this.d = context;
        this.c = obj;
    }
}
