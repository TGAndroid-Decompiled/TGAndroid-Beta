package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class vj9 implements View.OnClickListener {
    public final byte a;
    public final nk9 b;

    public vj9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        np9 Q2;
        qp9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                nk9Var.n0();
                return;
            case 1:
                nk9Var.u0();
                return;
            case 2:
                if (!nk9Var.Q.E2()) {
                    nk9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                rk9 rk9Var = nk9Var.Q.R3;
                if (rk9Var != null) {
                    rk9Var.k();
                    return;
                }
                return;
            case 4:
                rk9 rk9Var2 = nk9Var.Q.R3;
                if (rk9Var2 != null) {
                    rk9Var2.i();
                    return;
                }
                return;
            case 5:
                nk9Var.k0();
                return;
            case 6:
                nk9 nk9Var2 = this.b;
                if (nk9Var2.C0) {
                    nk9Var2.g0(true);
                    tj9 O2 = nk9Var2.Q.O2();
                    if (O2 != null) {
                        O2.O();
                        hl.F3(O2);
                        return;
                    }
                    return;
                }
                if (nk9Var2.B0 == null) {
                    a34 a34Var = new a34(nk9Var2, true, false, false, nk9Var2.getParentActivity(), true, null, nk9Var2.P, true, nk9Var2.getResourceProvider(), false, false);
                    nk9Var2.B0 = a34Var;
                    a34Var.setVisibility(8);
                    a34 a34Var2 = nk9Var2.B0;
                    a34Var2.x2 = false;
                    a34Var2.setDelegate(new gk9(nk9Var2));
                    int indexOfChild = nk9Var2.P.indexOfChild(nk9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = nk9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = rwe.e(-1, nk9Var2.f0(), 87);
                    e.bottomMargin = nk9Var2.U0;
                    nk9Var2.P.addView(nk9Var2.B0, indexOfChild, e);
                }
                int f0 = nk9Var2.f0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nk9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = rwe.e(-1, f0, 87);
                } else {
                    layoutParams.height = f0;
                }
                layoutParams.bottomMargin = nk9Var2.U0;
                nk9Var2.B0.setLayoutParams(layoutParams);
                nk9Var2.B0.setVisibility(0);
                nk9Var2.C0 = true;
                nk9Var2.E0 = f0 + nk9Var2.U0;
                tj9 O22 = nk9Var2.Q.O2();
                if (O22 != null) {
                    hl.u1(O22);
                }
                nk9Var2.d0();
                nk9Var2.c0.j(jz1.d, true);
                return;
            case 7:
                jw5 jw5Var = nk9Var.y0;
                if (jw5Var != null) {
                    jw5Var.v();
                    nk9Var.y0 = null;
                }
                final jw5 K = jw5.K(nk9Var, view);
                K.b0 = true;
                mk0 P2 = nk9Var.Q.P2();
                if (P2 != null && P2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, xd6.M0(2131753984, null), new uj9(nk9Var, P2, (byte) 6));
                if (P2 != null && P2.b() && !P2.a() && !P2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, xd6.M0(2131753990, null), new uj9(nk9Var, P2, (byte) 7));
                if (P2 != null && P2.b() && !P2.a() && P2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, xd6.M0(2131753987, null), new uj9(nk9Var, P2, (byte) 8));
                if (P2 != null && P2.b() && P2.a() && !P2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, xd6.M0(2131753989, null), new uj9(nk9Var, P2, (byte) 9));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = xd6.M0(2131753972, null);
                em9 em9Var = nk9Var.Q;
                Objects.requireNonNull(em9Var);
                K.i(z5, 2131231559, null, M0, new t72(em9Var, (byte) 1));
                boolean k2 = nk9Var.Q.k2();
                boolean n2 = nk9Var.Q.n2();
                if (k2 || n2) {
                    K.k();
                    if (k2) {
                        K.b(2131231572, xd6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                jw5 jw5Var2 = K;
                                nk9 nk9Var3 = nk9Var;
                                switch (b2) {
                                    case 0:
                                        nk9Var3.Q.q3(false);
                                        jw5Var2.v();
                                        return;
                                    default:
                                        nk9Var3.Q.q3(true);
                                        jw5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (n2) {
                        K.b(2131231573, xd6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                jw5 jw5Var2 = K;
                                nk9 nk9Var3 = nk9Var;
                                switch (b2) {
                                    case 0:
                                        nk9Var3.Q.q3(false);
                                        jw5Var2.v();
                                        return;
                                    default:
                                        nk9Var3.Q.q3(true);
                                        jw5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                nk9Var.y0 = K;
                return;
            case 8:
                jw5 jw5Var2 = nk9Var.y0;
                if (jw5Var2 != null) {
                    jw5Var2.v();
                    nk9Var.y0 = null;
                }
                em9 em9Var2 = nk9Var.Q;
                np9 np9Var = em9Var2.q4;
                if (np9Var == null && (Q2 = em9Var2.Q2()) != null && Q2.getModel() != null) {
                    View findFocus = nk9Var.Q.findFocus();
                    if ((findFocus instanceof tj9) && (q = Q2.q((tj9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        nk9Var.Q.e2(Q2);
                        if (Q2.I.add(pagetablecell)) {
                            Q2.w.invalidate();
                            Q2.v();
                        }
                        np9Var = Q2;
                    }
                }
                if (np9Var != null && np9Var.getModel() != null && !np9Var.I.isEmpty()) {
                    nk9Var.Q.K4(np9Var);
                    return;
                } else {
                    nk9Var.Q.Q1(aq9.t(2, 2));
                    return;
                }
            case 9:
                jw5 jw5Var3 = nk9Var.y0;
                if (jw5Var3 != null) {
                    jw5Var3.v();
                    nk9Var.y0 = null;
                }
                mk0 P22 = nk9Var.Q.P2();
                if (P22 != null) {
                    TL_iv.PageBlock pageBlock = P22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = nk9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                c82.W(parentActivity, str, new c55(nk9Var, pageblockmath, (byte) 28), nk9Var.getResourceProvider());
                return;
            case 10:
                nk9Var.u0();
                z87 z87Var = nk9Var.P0;
                if (z87Var != null) {
                    z87Var.f(true);
                    nk9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                nk9Var.Q.j4 = null;
                nk9Var.p0(90, 0);
                return;
            case 12:
                nk9Var.Q.W4();
                nk9Var.C0();
                return;
            case 13:
                nk9Var.Q.c4(view);
                return;
            case 14:
                nk9Var.Q.d4();
                return;
            case 15:
                nk9Var.Q.a4();
                return;
            default:
                nk9Var.Q.e4();
                return;
        }
    }
}
