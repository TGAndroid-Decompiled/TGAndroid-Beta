package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class ol9 implements View.OnClickListener {
    public final byte a;
    public final gm9 b;

    public ol9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        gr9 U2;
        jr9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.o0();
                return;
            case 1:
                gm9Var.v0();
                return;
            case 2:
                if (!gm9Var.Q.I2()) {
                    gm9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                km9 km9Var = gm9Var.Q.R3;
                if (km9Var != null) {
                    km9Var.k();
                    return;
                }
                return;
            case 4:
                km9 km9Var2 = gm9Var.Q.R3;
                if (km9Var2 != null) {
                    km9Var2.i();
                    return;
                }
                return;
            case 5:
                gm9Var.l0();
                return;
            case 6:
                gm9 gm9Var2 = this.b;
                if (gm9Var2.C0) {
                    gm9Var2.h0(true);
                    ml9 S2 = gm9Var2.Q.S2();
                    if (S2 != null) {
                        S2.P();
                        ol.F3(S2);
                        return;
                    }
                    return;
                }
                if (gm9Var2.B0 == null) {
                    r44 r44Var = new r44(gm9Var2, true, false, false, gm9Var2.getParentActivity(), true, null, gm9Var2.P, true, gm9Var2.getResourceProvider(), false, false);
                    gm9Var2.B0 = r44Var;
                    r44Var.setVisibility(8);
                    r44 r44Var2 = gm9Var2.B0;
                    r44Var2.x2 = false;
                    r44Var2.setDelegate(new zl9(gm9Var2));
                    int indexOfChild = gm9Var2.P.indexOfChild(gm9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = gm9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = sye.e(-1, gm9Var2.g0(), 87);
                    e.bottomMargin = gm9Var2.U0;
                    gm9Var2.P.addView(gm9Var2.B0, indexOfChild, e);
                }
                int g0 = gm9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gm9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = sye.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = gm9Var2.U0;
                gm9Var2.B0.setLayoutParams(layoutParams);
                gm9Var2.B0.setVisibility(0);
                gm9Var2.C0 = true;
                gm9Var2.E0 = g0 + gm9Var2.U0;
                ml9 S22 = gm9Var2.Q.S2();
                if (S22 != null) {
                    ol.u1(S22);
                }
                gm9Var2.e0();
                gm9Var2.c0.j(h02.d, true);
                return;
            case 7:
                by5 by5Var = gm9Var.y0;
                if (by5Var != null) {
                    by5Var.v();
                    gm9Var.y0 = null;
                }
                final by5 K = by5.K(gm9Var, view);
                K.b0 = true;
                jl0 T2 = gm9Var.Q.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, of6.M0(2131753984, null), new nl9(gm9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, of6.M0(2131753990, null), new nl9(gm9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, of6.M0(2131753987, null), new nl9(gm9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, of6.M0(2131753989, null), new nl9(gm9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = of6.M0(2131753972, null);
                xn9 xn9Var = gm9Var.Q;
                Objects.requireNonNull(xn9Var);
                K.i(z5, 2131231559, null, M0, new b92(xn9Var, (byte) 1));
                boolean o2 = gm9Var.Q.o2();
                boolean r2 = gm9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231572, of6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                by5 by5Var2 = K;
                                gm9 gm9Var3 = gm9Var;
                                switch (b2) {
                                    case 0:
                                        gm9Var3.Q.u3(false);
                                        by5Var2.v();
                                        return;
                                    default:
                                        gm9Var3.Q.u3(true);
                                        by5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231573, of6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                by5 by5Var2 = K;
                                gm9 gm9Var3 = gm9Var;
                                switch (b2) {
                                    case 0:
                                        gm9Var3.Q.u3(false);
                                        by5Var2.v();
                                        return;
                                    default:
                                        gm9Var3.Q.u3(true);
                                        by5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                gm9Var.y0 = K;
                return;
            case 8:
                by5 by5Var2 = gm9Var.y0;
                if (by5Var2 != null) {
                    by5Var2.v();
                    gm9Var.y0 = null;
                }
                xn9 xn9Var2 = gm9Var.Q;
                gr9 gr9Var = xn9Var2.q4;
                if (gr9Var == null && (U2 = xn9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = gm9Var.Q.findFocus();
                    if ((findFocus instanceof ml9) && (q = U2.q((ml9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        gm9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        gr9Var = U2;
                    }
                }
                if (gr9Var != null && gr9Var.getModel() != null && !gr9Var.I.isEmpty()) {
                    gm9Var.Q.O4(gr9Var);
                    return;
                } else {
                    gm9Var.Q.U1(tr9.t(2, 2));
                    return;
                }
            case 9:
                by5 by5Var3 = gm9Var.y0;
                if (by5Var3 != null) {
                    by5Var3.v();
                    gm9Var.y0 = null;
                }
                jl0 T22 = gm9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = gm9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                j92.o0(parentActivity, str, new t65(gm9Var, pageblockmath, (byte) 28), gm9Var.getResourceProvider());
                return;
            case 10:
                gm9Var.v0();
                sa7 sa7Var = gm9Var.P0;
                if (sa7Var != null) {
                    sa7Var.f(true);
                    gm9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                gm9Var.Q.j4 = null;
                gm9Var.q0(90, 0);
                return;
            case 12:
                gm9Var.Q.a5();
                gm9Var.D0();
                return;
            case 13:
                gm9Var.Q.g4(view);
                return;
            case 14:
                gm9Var.Q.h4();
                return;
            case 15:
                gm9Var.Q.e4();
                return;
            default:
                gm9Var.Q.i4();
                return;
        }
    }
}
