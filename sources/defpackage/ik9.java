package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
public final class ik9 implements View.OnClickListener {
    public final byte a;
    public final zk9 b;

    public ik9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tp9 W2;
        wp9 q;
        String str;
        byte b = this.a;
        kmc kmcVar = null;
        r7 = null;
        flc flcVar = null;
        kmcVar = null;
        final zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.v0();
                return;
            case 1:
                zk9Var.C0();
                return;
            case 2:
                if (!zk9Var.T.K2()) {
                    zk9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                dl9 dl9Var = zk9Var.T.U3;
                if (dl9Var != null) {
                    dl9Var.k();
                    return;
                }
                return;
            case 4:
                dl9 dl9Var2 = zk9Var.T.U3;
                if (dl9Var2 != null) {
                    dl9Var2.i();
                    return;
                }
                return;
            case 5:
                zk9Var.s0();
                return;
            case 6:
                zk9 zk9Var2 = this.b;
                if (zk9Var2.F0) {
                    zk9Var2.o0(true);
                    gk9 U2 = zk9Var2.T.U2();
                    if (U2 != null) {
                        U2.P();
                        pm.J3(U2);
                        return;
                    }
                    return;
                }
                if (zk9Var2.E0 == null) {
                    w34 w34Var = new w34(zk9Var2, true, false, false, zk9Var2.getParentActivity(), true, null, zk9Var2.S, true, zk9Var2.getResourceProvider(), false, false);
                    zk9Var2.E0 = w34Var;
                    w34Var.setVisibility(8);
                    w34 w34Var2 = zk9Var2.E0;
                    w34Var2.z2 = false;
                    w34Var2.setDelegate(new sk9(zk9Var2));
                    int indexOfChild = zk9Var2.S.indexOfChild(zk9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = zk9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = g2i.e(-1, zk9Var2.n0(), 87);
                    e.bottomMargin = zk9Var2.X0;
                    zk9Var2.S.addView(zk9Var2.E0, indexOfChild, e);
                }
                int n0 = zk9Var2.n0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = g2i.e(-1, n0, 87);
                } else {
                    layoutParams.height = n0;
                }
                layoutParams.bottomMargin = zk9Var2.X0;
                zk9Var2.E0.setLayoutParams(layoutParams);
                zk9Var2.E0.setVisibility(0);
                zk9Var2.F0 = true;
                zk9Var2.H0 = n0 + zk9Var2.X0;
                gk9 U22 = zk9Var2.T.U2();
                if (U22 != null) {
                    pm.x1(U22);
                }
                zk9Var2.l0();
                zk9Var2.f0.j(hz1.d, true);
                return;
            case 7:
                wx5 wx5Var = zk9Var.B0;
                if (wx5Var != null) {
                    wx5Var.v();
                    zk9Var.B0 = null;
                }
                final wx5 K = wx5.K(zk9Var, view);
                K.h0 = true;
                hm0 V2 = zk9Var.T.V2();
                if (V2 != null && V2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, rf6.M0(2131753952, null), new hk9(zk9Var, V2, (byte) 6));
                if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, rf6.M0(2131753958, null), new hk9(zk9Var, V2, (byte) 7));
                if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, rf6.M0(2131753955, null), new hk9(zk9Var, V2, (byte) 8));
                if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, rf6.M0(2131753957, null), new hk9(zk9Var, V2, (byte) 9));
                if (V2 != null && (V2.b instanceof mkc)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = rf6.M0(2131753940, null);
                om9 om9Var = zk9Var.T;
                Objects.requireNonNull(om9Var);
                K.i(z5, 2131231562, null, M0, new v72(om9Var, (byte) 1));
                boolean q2 = zk9Var.T.q2();
                boolean t2 = zk9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(2131231575, rf6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                wx5 wx5Var2 = K;
                                zk9 zk9Var3 = zk9Var;
                                switch (b2) {
                                    case 0:
                                        zk9Var3.T.w3(false);
                                        wx5Var2.v();
                                        return;
                                    default:
                                        zk9Var3.T.w3(true);
                                        wx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(2131231576, rf6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                wx5 wx5Var2 = K;
                                zk9 zk9Var3 = zk9Var;
                                switch (b2) {
                                    case 0:
                                        zk9Var3.T.w3(false);
                                        wx5Var2.v();
                                        return;
                                    default:
                                        zk9Var3.T.w3(true);
                                        wx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                zk9Var.B0 = K;
                return;
            case 8:
                wx5 wx5Var2 = zk9Var.B0;
                if (wx5Var2 != null) {
                    wx5Var2.v();
                    zk9Var.B0 = null;
                }
                om9 om9Var2 = zk9Var.T;
                tp9 tp9Var = om9Var2.t4;
                if (tp9Var == null && (W2 = om9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = zk9Var.T.findFocus();
                    if ((findFocus instanceof gk9) && (q = W2.q((gk9) findFocus)) != null) {
                        kmcVar = q.b;
                    }
                    if (kmcVar != null) {
                        zk9Var.T.k2(W2);
                        if (W2.L.add(kmcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        tp9Var = W2;
                    }
                }
                if (tp9Var != null && tp9Var.getModel() != null && !tp9Var.L.isEmpty()) {
                    zk9Var.T.Q4(tp9Var);
                    return;
                } else {
                    zk9Var.T.W1(cq9.t(2, 2));
                    return;
                }
            case 9:
                wx5 wx5Var3 = zk9Var.B0;
                if (wx5Var3 != null) {
                    wx5Var3.v();
                    zk9Var.B0 = null;
                }
                hm0 V22 = zk9Var.T.V2();
                if (V22 != null) {
                    wjc wjcVar = V22.b;
                    if (wjcVar instanceof flc) {
                        flcVar = (flc) wjcVar;
                    }
                }
                Activity parentActivity = zk9Var.getParentActivity();
                if (flcVar != null && !TextUtils.isEmpty(flcVar.source)) {
                    str = flcVar.source;
                } else {
                    str = "";
                }
                b82.o0(parentActivity, str, new li9(zk9Var, flcVar, (byte) 2), zk9Var.getResourceProvider());
                return;
            case 10:
                zk9Var.C0();
                w97 w97Var = zk9Var.S0;
                if (w97Var != null) {
                    w97Var.f(true);
                    zk9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                zk9Var.T.m4 = null;
                zk9Var.x0(90, 0);
                return;
            case 12:
                zk9Var.T.c5();
                zk9Var.L0();
                return;
            case 13:
                zk9Var.T.i4(view);
                return;
            case 14:
                zk9Var.T.j4();
                return;
            case 15:
                zk9Var.T.g4();
                return;
            default:
                zk9Var.T.k4();
                return;
        }
    }
}
