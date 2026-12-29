package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.ui.ActionBar.e;
public final class us implements qg9 {
    public final byte a;
    public final ax7 b;
    public final Object c;
    public final Object d;

    public us(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ax7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void f(int i, View view) {
        bda bdaVar;
        k2d user;
        d5d d5dVar;
        int i2;
        byte b = this.a;
        String str = null;
        Object obj = this.c;
        Object obj2 = this.d;
        ax7 ax7Var = this.b;
        boolean z = false;
        boolean z2 = false;
        z = false;
        switch (b) {
            case 0:
                at atVar = (at) ax7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zs zsVar = (zs) view;
                f96 f96Var = (f96) atVar.i3.get(i);
                if (f96Var.e && !t9f.n()) {
                    eVar.showDialog(new dv8(eVar, 10, true));
                    return;
                } else if (!duh.a(f96Var)) {
                    yb6 yb6Var = new yb6(context);
                    yb6Var.a = i;
                    atVar.j3.v0(yb6Var);
                    duh.b(f96Var);
                    int i3 = zs.h;
                    zsVar.b(true, true);
                    for (int i4 = 0; i4 < atVar.getChildCount(); i4++) {
                        zs zsVar2 = (zs) atVar.getChildAt(i4);
                        if (zsVar2 != zsVar) {
                            zsVar2.b(false, true);
                        }
                    }
                    ex7.e().k(302, 5, f96Var);
                    return;
                } else {
                    return;
                }
            case 1:
                a45 a45Var = (a45) ax7Var;
                LinkedHashMap linkedHashMap = a45Var.Y1;
                y35 y35Var = (y35) obj;
                cl2 cl2Var = (cl2) obj2;
                uy0 uy0Var = a45Var.c;
                v6f G = a45Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d == 1 && G.a == 3) {
                        qk.l(a45Var.getContext(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), null, new r35(a45Var, (byte) 0), new q35(a45Var, (byte) 1), false, false, a45Var.K0).P();
                        return;
                    } else if (y35Var != null) {
                        if (G.J(x35.class)) {
                            a45Var.e1(G.d);
                            return;
                        }
                        Object obj3 = G.H;
                        if (obj3 instanceof k2d) {
                            a45Var.e1(((k2d) obj3).id);
                            return;
                        } else if (obj3 instanceof bxb) {
                            a45Var.e1(-((bxb) obj3).id);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        Object obj4 = G.H;
                        if (obj4 instanceof k2d) {
                            if (cl2Var != null) {
                                k2d k2dVar = (k2d) obj4;
                                ch9 ch9Var = a45Var.m1;
                                if (linkedHashMap.remove(Long.valueOf(k2dVar.id)) == null) {
                                    int size = linkedHashMap.size();
                                    a45Var.T1.getClass();
                                    if (size >= 10) {
                                        new v41(uy0Var, a45Var.K0).Q(2131623982, 36, fj6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                        try {
                                            uy0Var.performHapticFeedback(3, 2);
                                            return;
                                        } catch (Exception unused) {
                                            return;
                                        }
                                    }
                                    linkedHashMap.put(Long.valueOf(k2dVar.id), k2dVar);
                                }
                                boolean containsKey = linkedHashMap.containsKey(Long.valueOf(k2dVar.id));
                                for (int i5 = 0; i5 < a45Var.h2.H.size(); i5++) {
                                    v6f G2 = a45Var.h2.G(i5);
                                    if (G2 != null && (G2.H instanceof k2d) && G2.y == k2dVar.id) {
                                        G2.e = containsKey;
                                    }
                                }
                                for (int i6 = 0; i6 < ch9Var.getChildCount(); i6++) {
                                    View childAt = ch9Var.getChildAt(i6);
                                    if ((childAt instanceof bda) && (user = (bdaVar = (bda) childAt).getUser()) != null && user.id == k2dVar.id) {
                                        bdaVar.c(containsKey, true);
                                    }
                                }
                                w61 w61Var = a45Var.Z1;
                                if (w61Var != null) {
                                    w61Var.c(linkedHashMap.size(), true);
                                    w61Var.setEnabled(!linkedHashMap.isEmpty());
                                    return;
                                }
                                return;
                            }
                            k2d k2dVar2 = (k2d) obj4;
                            nm.x1(a45Var.o2);
                            if (a45Var.R1) {
                                w8b w8bVar = new w8b(a45Var.getContext(), a45Var.K0, k2dVar2, new q35(a45Var, (byte) 2));
                                if (!nm.S1()) {
                                    w8bVar.U(a45Var.i1);
                                }
                                w8bVar.show();
                                return;
                            } else if (faf.b(k2dVar2.id)) {
                                h50.w(fj6.a0(null, null, 2131743157, gj3.s(k2dVar2.id)), new v41(uy0Var, a45Var.K0), 2131624012, 36);
                                return;
                            } else {
                                x45 x45Var = new x45(a45Var.getContext(), a45Var.a, k2dVar2.id, mp0.d(mp0.c(1, a45Var.g2)), new r35(a45Var, (byte) 2));
                                long j = k2dVar2.id;
                                zzf zzfVar = a45Var.S1;
                                if (zzfVar != null && zzfVar.e(j)) {
                                    z = true;
                                }
                                x45Var.W0(z);
                                x45Var.show();
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 2:
                if8 if8Var = (if8) ax7Var;
                hg6 hg6Var = (hg6) view;
                mg6 mg6Var = hg6Var.O;
                h16 I = h16.I((amb) obj, new y73(), view);
                I.p(15, -1, fj6.a0(null, null, 2131748444, fj6.x(mg6Var.d, true)));
                I.k();
                I.b(2131232281, fj6.M0(2131747318, null), new m66((lmb) obj2, mg6Var, (byte) 19), false);
                I.l(2131232118, fj6.M0(2131751690, null), new m66(if8Var, hg6Var, (byte) 20), !mg6Var.e);
                I.l(2131232123, fj6.M0(2131751521, null), new m66(if8Var, mg6Var, (byte) 21), (if8Var.Q == t9f.h(if8Var.R).e() || if8Var.e()) ? true : true);
                I.c0();
                return;
            case 3:
                ((j59) ax7Var).w0((Context) obj2, (String) obj, view, i);
                return;
            case 4:
                uba ubaVar = (uba) ax7Var;
                ubf ubfVar = (ubf) obj;
                y73 y73Var = (y73) obj2;
                if (view instanceof yoa) {
                    dc7 message = ((yoa) view).getMessage();
                    if (message != null) {
                        bu3.q(ubaVar.a).v(ubaVar);
                        if (ubaVar.a2 != null) {
                            pg4.I(ubaVar.a).g(ubaVar.a2.I0());
                            ubaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                ubaVar.a2 = message;
                                bu3.q(ubaVar.a).a(W0, message, ubaVar);
                                pg4.I(ubaVar.a).a0(message.I0(), message, 1, 0);
                                return;
                            }
                            return;
                        }
                        ubaVar.Z1.a(message);
                        uba ubaVar2 = ubaVar.U1;
                        if (ubaVar2 != null) {
                            ubaVar2.dismiss();
                        }
                        ubaVar.dismiss();
                        return;
                    }
                    return;
                }
                v6f G3 = ubaVar.i2.G(i - 1);
                if (G3 != null) {
                    int i7 = G3.d;
                    if (i7 == 1) {
                        new uba(ubaVar.getContext(), true, ubaVar, ubfVar, y73Var).show();
                        return;
                    } else if (i7 == 2) {
                        ubaVar.Y1.b();
                        return;
                    } else if (i7 == 3) {
                        ubaVar.Y0();
                        return;
                    } else if (i7 == 4) {
                        ubaVar.X0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                uib uibVar = (uib) ax7Var;
                Context context2 = (Context) obj2;
                hlb hlbVar = (hlb) obj;
                qx3 qx3Var = uibVar.T1;
                qx3 qx3Var2 = uibVar.S1;
                v6f G4 = uibVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(sib.class) && (d5dVar = uibVar.a2) != null && !uib.X0(d5dVar)) {
                        oib oibVar = new oib(context2, uibVar.a);
                        fd6 fd6Var = new fd6();
                        fd6Var.c = qx3Var2.d.getText().toString();
                        if (uibVar.g2) {
                            str = qx3Var.d.getText().toString();
                        }
                        fd6Var.b = str;
                        d5d d5dVar2 = uibVar.a2;
                        fd6Var.d = d5dVar2;
                        fd6Var.e = uibVar.i2;
                        fd6Var.f = uibVar.h2;
                        fq9 fq9Var = new fq9(uibVar, (byte) 20);
                        oibVar.K = fd6Var;
                        if (d5dVar2 != null && (d5dVar2.photo != null || dc7.Y4(d5dVar2.document))) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        bd7 bd7Var = oibVar.y;
                        bd7Var.setVisibility(i2);
                        oibVar.f.b(oibVar.a, fd6Var, false);
                        oibVar.x.a(!fd6Var.f, false);
                        bd7Var.a(!fd6Var.e, false);
                        oibVar.L = fq9Var;
                        oibVar.e.setImageDrawable(new zm5(hlbVar, (byte) 7));
                        oibVar.show();
                        return;
                    } else if (G4.d == 2 && (view instanceof tie)) {
                        boolean z3 = !uibVar.g2;
                        uibVar.g2 = z3;
                        ((tie) view).setChecked(z3);
                        uibVar.R1.O(true);
                        if (uibVar.g2) {
                            qx3Var.requestFocus();
                            return;
                        } else {
                            qx3Var2.requestFocus();
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public us(ax7 ax7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = context;
        this.c = obj;
    }
}
