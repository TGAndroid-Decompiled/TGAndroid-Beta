package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class rn9 implements View.OnClickListener {
    public final byte a;
    public final ko9 b;

    public rn9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        kt9 U2;
        nt9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.p0();
                return;
            case 1:
                ko9Var.w0();
                return;
            case 2:
                if (!ko9Var.Q.I2()) {
                    ko9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                oo9 oo9Var = ko9Var.Q.S3;
                if (oo9Var != null) {
                    oo9Var.k();
                    return;
                }
                return;
            case 4:
                oo9 oo9Var2 = ko9Var.Q.S3;
                if (oo9Var2 != null) {
                    oo9Var2.i();
                    return;
                }
                return;
            case 5:
                ko9Var.m0();
                return;
            case 6:
                ko9 ko9Var2 = this.b;
                if (ko9Var2.C0) {
                    ko9Var2.i0(true);
                    pn9 S2 = ko9Var2.Q.S2();
                    if (S2 != null) {
                        S2.P();
                        am.H3(S2);
                        return;
                    }
                    return;
                }
                if (ko9Var2.B0 == null) {
                    y44 y44Var = new y44(ko9Var2, true, false, false, ko9Var2.getParentActivity(), true, null, ko9Var2.P, true, ko9Var2.getResourceProvider(), false, false);
                    ko9Var2.B0 = y44Var;
                    y44Var.setVisibility(8);
                    y44 y44Var2 = ko9Var2.B0;
                    y44Var2.x2 = false;
                    y44Var2.setDelegate(new do9(ko9Var2));
                    int indexOfChild = ko9Var2.P.indexOfChild(ko9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = ko9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = b1f.e(-1, ko9Var2.h0(), 87);
                    e.bottomMargin = ko9Var2.U0;
                    ko9Var2.P.addView(ko9Var2.B0, indexOfChild, e);
                }
                int h0 = ko9Var2.h0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ko9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = b1f.e(-1, h0, 87);
                } else {
                    layoutParams.height = h0;
                }
                layoutParams.bottomMargin = ko9Var2.U0;
                ko9Var2.B0.setLayoutParams(layoutParams);
                ko9Var2.B0.setVisibility(0);
                ko9Var2.C0 = true;
                ko9Var2.E0 = h0 + ko9Var2.U0;
                pn9 S22 = ko9Var2.Q.S2();
                if (S22 != null) {
                    am.w1(S22);
                }
                ko9Var2.f0();
                ko9Var2.c0.j(n02.d, true);
                return;
            case 7:
                uz5 uz5Var = ko9Var.y0;
                if (uz5Var != null) {
                    uz5Var.v();
                    ko9Var.y0 = null;
                }
                final uz5 K = uz5.K(ko9Var, view);
                K.h0 = true;
                wl0 T2 = ko9Var.Q.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, jh6.M0(2131753984, null), new qn9(ko9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, jh6.M0(2131753990, null), new qn9(ko9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, jh6.M0(2131753987, null), new qn9(ko9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, jh6.M0(2131753989, null), new qn9(ko9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = jh6.M0(2131753972, null);
                cq9 cq9Var = ko9Var.Q;
                Objects.requireNonNull(cq9Var);
                K.i(z5, 2131231559, null, M0, new i92(cq9Var, (byte) 1));
                boolean o2 = ko9Var.Q.o2();
                boolean r2 = ko9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231572, jh6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                uz5 uz5Var2 = K;
                                ko9 ko9Var3 = ko9Var;
                                switch (b2) {
                                    case 0:
                                        ko9Var3.Q.u3(false);
                                        uz5Var2.v();
                                        return;
                                    default:
                                        ko9Var3.Q.u3(true);
                                        uz5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231573, jh6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                uz5 uz5Var2 = K;
                                ko9 ko9Var3 = ko9Var;
                                switch (b2) {
                                    case 0:
                                        ko9Var3.Q.u3(false);
                                        uz5Var2.v();
                                        return;
                                    default:
                                        ko9Var3.Q.u3(true);
                                        uz5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ko9Var.y0 = K;
                return;
            case 8:
                uz5 uz5Var2 = ko9Var.y0;
                if (uz5Var2 != null) {
                    uz5Var2.v();
                    ko9Var.y0 = null;
                }
                cq9 cq9Var2 = ko9Var.Q;
                kt9 kt9Var = cq9Var2.r4;
                if (kt9Var == null && (U2 = cq9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = ko9Var.Q.findFocus();
                    if ((findFocus instanceof pn9) && (q = U2.q((pn9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ko9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        kt9Var = U2;
                    }
                }
                if (kt9Var != null && kt9Var.getModel() != null && !kt9Var.I.isEmpty()) {
                    ko9Var.Q.O4(kt9Var);
                    return;
                } else {
                    ko9Var.Q.U1(xt9.t(2, 2));
                    return;
                }
            case 9:
                uz5 uz5Var3 = ko9Var.y0;
                if (uz5Var3 != null) {
                    uz5Var3.v();
                    ko9Var.y0 = null;
                }
                wl0 T22 = ko9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = ko9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                q92.o0(parentActivity, str, new yn9(ko9Var, pageblockmath, (byte) 0), ko9Var.getResourceProvider());
                return;
            case 10:
                ko9Var.w0();
                dc7 dc7Var = ko9Var.P0;
                if (dc7Var != null) {
                    dc7Var.f(true);
                    ko9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                ko9Var.Q.k4 = null;
                ko9Var.r0(90, 0);
                return;
            case 12:
                ko9Var.Q.a5();
                ko9Var.E0();
                return;
            case 13:
                ko9Var.Q.g4(view);
                return;
            case 14:
                ko9Var.Q.h4();
                return;
            case 15:
                ko9Var.Q.e4();
                return;
            default:
                ko9Var.Q.i4();
                return;
        }
    }
}
