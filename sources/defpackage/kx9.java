package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class kx9 implements View.OnClickListener {
    public final byte a;
    public final ey9 b;

    public kx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        c3a W2;
        f3a q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.w0();
                return;
            case 1:
                ey9Var.D0();
                return;
            case 2:
                if (!ey9Var.T.K2()) {
                    ey9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                iy9 iy9Var = ey9Var.T.U3;
                if (iy9Var != null) {
                    iy9Var.k();
                    return;
                }
                return;
            case 4:
                iy9 iy9Var2 = ey9Var.T.U3;
                if (iy9Var2 != null) {
                    iy9Var2.i();
                    return;
                }
                return;
            case 5:
                ey9Var.t0();
                return;
            case 6:
                ey9 ey9Var2 = this.b;
                if (ey9Var2.F0) {
                    ey9Var2.p0(true);
                    ix9 U2 = ey9Var2.T.U2();
                    if (U2 != null) {
                        U2.P();
                        an.J3(U2);
                        return;
                    }
                    return;
                }
                if (ey9Var2.E0 == null) {
                    j94 j94Var = new j94(ey9Var2, true, false, false, ey9Var2.getParentActivity(), true, null, ey9Var2.S, true, ey9Var2.getResourceProvider(), false, false);
                    ey9Var2.E0 = j94Var;
                    j94Var.setVisibility(8);
                    j94 j94Var2 = ey9Var2.E0;
                    j94Var2.z2 = false;
                    j94Var2.setDelegate(new wx9(ey9Var2));
                    int indexOfChild = ey9Var2.S.indexOfChild(ey9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = ey9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = tzg.e(-1, ey9Var2.o0(), 87);
                    e.bottomMargin = ey9Var2.X0;
                    ey9Var2.S.addView(ey9Var2.E0, indexOfChild, e);
                }
                int o0 = ey9Var2.o0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ey9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = tzg.e(-1, o0, 87);
                } else {
                    layoutParams.height = o0;
                }
                layoutParams.bottomMargin = ey9Var2.X0;
                ey9Var2.E0.setLayoutParams(layoutParams);
                ey9Var2.E0.setVisibility(0);
                ey9Var2.F0 = true;
                ey9Var2.H0 = o0 + ey9Var2.X0;
                ix9 U22 = ey9Var2.T.U2();
                if (U22 != null) {
                    an.x1(U22);
                }
                ey9Var2.m0();
                ey9Var2.f0.j(f22.d, true);
                return;
            case 7:
                y66 y66Var = ey9Var.B0;
                if (y66Var != null) {
                    y66Var.v();
                    ey9Var.B0 = null;
                }
                final y66 K = y66.K(ey9Var, view);
                K.h0 = true;
                jn0 V2 = ey9Var.T.V2();
                if (V2 != null && V2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, qo6.M0(2131753952, null), new jx9(ey9Var, V2, (byte) 6));
                if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, qo6.M0(2131753958, null), new jx9(ey9Var, V2, (byte) 7));
                if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, qo6.M0(2131753955, null), new jx9(ey9Var, V2, (byte) 8));
                if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, qo6.M0(2131753957, null), new jx9(ey9Var, V2, (byte) 9));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = qo6.M0(2131753940, null);
                uz9 uz9Var = ey9Var.T;
                Objects.requireNonNull(uz9Var);
                K.i(z5, 2131231562, null, M0, new bb2(uz9Var, (byte) 1));
                boolean q2 = ey9Var.T.q2();
                boolean t2 = ey9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(2131231575, qo6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                y66 y66Var2 = K;
                                ey9 ey9Var3 = ey9Var;
                                switch (b2) {
                                    case 0:
                                        ey9Var3.T.w3(false);
                                        y66Var2.v();
                                        return;
                                    default:
                                        ey9Var3.T.w3(true);
                                        y66Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(2131231576, qo6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                y66 y66Var2 = K;
                                ey9 ey9Var3 = ey9Var;
                                switch (b2) {
                                    case 0:
                                        ey9Var3.T.w3(false);
                                        y66Var2.v();
                                        return;
                                    default:
                                        ey9Var3.T.w3(true);
                                        y66Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ey9Var.B0 = K;
                return;
            case 8:
                y66 y66Var2 = ey9Var.B0;
                if (y66Var2 != null) {
                    y66Var2.v();
                    ey9Var.B0 = null;
                }
                uz9 uz9Var2 = ey9Var.T;
                c3a c3aVar = uz9Var2.t4;
                if (c3aVar == null && (W2 = uz9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = ey9Var.T.findFocus();
                    if ((findFocus instanceof ix9) && (q = W2.q((ix9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ey9Var.T.k2(W2);
                        if (W2.L.add(pagetablecell)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        c3aVar = W2;
                    }
                }
                if (c3aVar != null && c3aVar.getModel() != null && !c3aVar.L.isEmpty()) {
                    ey9Var.T.Q4(c3aVar);
                    return;
                } else {
                    ey9Var.T.W1(p3a.t(2, 2));
                    return;
                }
            case 9:
                y66 y66Var3 = ey9Var.B0;
                if (y66Var3 != null) {
                    y66Var3.v();
                    ey9Var.B0 = null;
                }
                jn0 V22 = ey9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = ey9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                ib2.p0(parentActivity, str, new pu9(ey9Var, pageblockmath, (byte) 3), ey9Var.getResourceProvider());
                return;
            case 10:
                ey9Var.D0();
                vj7 vj7Var = ey9Var.S0;
                if (vj7Var != null) {
                    vj7Var.f(true);
                    ey9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                ey9Var.T.m4 = null;
                ey9Var.y0(90, 0);
                return;
            case 12:
                ey9Var.T.c5();
                ey9Var.L0();
                return;
            case 13:
                ey9Var.T.i4(view);
                return;
            case 14:
                ey9Var.T.j4();
                return;
            case 15:
                ey9Var.T.g4();
                return;
            default:
                ey9Var.T.k4();
                return;
        }
    }
}
