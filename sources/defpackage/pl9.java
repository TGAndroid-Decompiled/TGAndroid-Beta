package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class pl9 implements View.OnClickListener {
    public final byte a;
    public final hm9 b;

    public pl9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        hr9 U2;
        kr9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.o0();
                return;
            case 1:
                hm9Var.v0();
                return;
            case 2:
                if (!hm9Var.Q.I2()) {
                    hm9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                lm9 lm9Var = hm9Var.Q.R3;
                if (lm9Var != null) {
                    lm9Var.k();
                    return;
                }
                return;
            case 4:
                lm9 lm9Var2 = hm9Var.Q.R3;
                if (lm9Var2 != null) {
                    lm9Var2.i();
                    return;
                }
                return;
            case 5:
                hm9Var.l0();
                return;
            case 6:
                hm9 hm9Var2 = this.b;
                if (hm9Var2.C0) {
                    hm9Var2.h0(true);
                    nl9 S2 = hm9Var2.Q.S2();
                    if (S2 != null) {
                        S2.P();
                        ol.F3(S2);
                        return;
                    }
                    return;
                }
                if (hm9Var2.B0 == null) {
                    r44 r44Var = new r44(hm9Var2, true, false, false, hm9Var2.getParentActivity(), true, null, hm9Var2.P, true, hm9Var2.getResourceProvider(), false, false);
                    hm9Var2.B0 = r44Var;
                    r44Var.setVisibility(8);
                    r44 r44Var2 = hm9Var2.B0;
                    r44Var2.x2 = false;
                    r44Var2.setDelegate(new am9(hm9Var2));
                    int indexOfChild = hm9Var2.P.indexOfChild(hm9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = hm9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = tye.e(-1, hm9Var2.g0(), 87);
                    e.bottomMargin = hm9Var2.U0;
                    hm9Var2.P.addView(hm9Var2.B0, indexOfChild, e);
                }
                int g0 = hm9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hm9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = tye.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = hm9Var2.U0;
                hm9Var2.B0.setLayoutParams(layoutParams);
                hm9Var2.B0.setVisibility(0);
                hm9Var2.C0 = true;
                hm9Var2.E0 = g0 + hm9Var2.U0;
                nl9 S22 = hm9Var2.Q.S2();
                if (S22 != null) {
                    ol.u1(S22);
                }
                hm9Var2.e0();
                hm9Var2.c0.j(h02.d, true);
                return;
            case 7:
                cy5 cy5Var = hm9Var.y0;
                if (cy5Var != null) {
                    cy5Var.v();
                    hm9Var.y0 = null;
                }
                final cy5 K = cy5.K(hm9Var, view);
                K.b0 = true;
                jl0 T2 = hm9Var.Q.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, pf6.M0(2131753984, null), new ol9(hm9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, pf6.M0(2131753990, null), new ol9(hm9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, pf6.M0(2131753987, null), new ol9(hm9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, pf6.M0(2131753989, null), new ol9(hm9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = pf6.M0(2131753972, null);
                yn9 yn9Var = hm9Var.Q;
                Objects.requireNonNull(yn9Var);
                K.i(z5, 2131231559, null, M0, new b92(yn9Var, (byte) 1));
                boolean o2 = hm9Var.Q.o2();
                boolean r2 = hm9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231572, pf6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                cy5 cy5Var2 = K;
                                hm9 hm9Var3 = hm9Var;
                                switch (b2) {
                                    case 0:
                                        hm9Var3.Q.u3(false);
                                        cy5Var2.v();
                                        return;
                                    default:
                                        hm9Var3.Q.u3(true);
                                        cy5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231573, pf6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                cy5 cy5Var2 = K;
                                hm9 hm9Var3 = hm9Var;
                                switch (b2) {
                                    case 0:
                                        hm9Var3.Q.u3(false);
                                        cy5Var2.v();
                                        return;
                                    default:
                                        hm9Var3.Q.u3(true);
                                        cy5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                hm9Var.y0 = K;
                return;
            case 8:
                cy5 cy5Var2 = hm9Var.y0;
                if (cy5Var2 != null) {
                    cy5Var2.v();
                    hm9Var.y0 = null;
                }
                yn9 yn9Var2 = hm9Var.Q;
                hr9 hr9Var = yn9Var2.q4;
                if (hr9Var == null && (U2 = yn9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = hm9Var.Q.findFocus();
                    if ((findFocus instanceof nl9) && (q = U2.q((nl9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        hm9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        hr9Var = U2;
                    }
                }
                if (hr9Var != null && hr9Var.getModel() != null && !hr9Var.I.isEmpty()) {
                    hm9Var.Q.O4(hr9Var);
                    return;
                } else {
                    hm9Var.Q.U1(ur9.t(2, 2));
                    return;
                }
            case 9:
                cy5 cy5Var3 = hm9Var.y0;
                if (cy5Var3 != null) {
                    cy5Var3.v();
                    hm9Var.y0 = null;
                }
                jl0 T22 = hm9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = hm9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                j92.o0(parentActivity, str, new u65(hm9Var, pageblockmath, (byte) 28), hm9Var.getResourceProvider());
                return;
            case 10:
                hm9Var.v0();
                ta7 ta7Var = hm9Var.P0;
                if (ta7Var != null) {
                    ta7Var.f(true);
                    hm9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                hm9Var.Q.j4 = null;
                hm9Var.q0(90, 0);
                return;
            case 12:
                hm9Var.Q.a5();
                hm9Var.D0();
                return;
            case 13:
                hm9Var.Q.g4(view);
                return;
            case 14:
                hm9Var.Q.h4();
                return;
            case 15:
                hm9Var.Q.e4();
                return;
            default:
                hm9Var.Q.i4();
                return;
        }
    }
}
