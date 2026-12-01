package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class vk9 implements View.OnClickListener {
    public final byte a;
    public final nl9 b;

    public vk9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        nq9 T2;
        qq9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.n0();
                return;
            case 1:
                nl9Var.u0();
                return;
            case 2:
                if (!nl9Var.Q.H2()) {
                    nl9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                rl9 rl9Var = nl9Var.Q.R3;
                if (rl9Var != null) {
                    rl9Var.k();
                    return;
                }
                return;
            case 4:
                rl9 rl9Var2 = nl9Var.Q.R3;
                if (rl9Var2 != null) {
                    rl9Var2.i();
                    return;
                }
                return;
            case 5:
                nl9Var.k0();
                return;
            case 6:
                nl9 nl9Var2 = this.b;
                if (nl9Var2.C0) {
                    nl9Var2.g0(true);
                    tk9 R2 = nl9Var2.Q.R2();
                    if (R2 != null) {
                        R2.O();
                        gl.F3(R2);
                        return;
                    }
                    return;
                }
                if (nl9Var2.B0 == null) {
                    w34 w34Var = new w34(nl9Var2, true, false, false, nl9Var2.getParentActivity(), true, null, nl9Var2.P, true, nl9Var2.getResourceProvider(), false, false);
                    nl9Var2.B0 = w34Var;
                    w34Var.setVisibility(8);
                    w34 w34Var2 = nl9Var2.B0;
                    w34Var2.x2 = false;
                    w34Var2.setDelegate(new gl9(nl9Var2));
                    int indexOfChild = nl9Var2.P.indexOfChild(nl9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = nl9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = rxe.e(-1, nl9Var2.f0(), 87);
                    e.bottomMargin = nl9Var2.U0;
                    nl9Var2.P.addView(nl9Var2.B0, indexOfChild, e);
                }
                int f0 = nl9Var2.f0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nl9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = rxe.e(-1, f0, 87);
                } else {
                    layoutParams.height = f0;
                }
                layoutParams.bottomMargin = nl9Var2.U0;
                nl9Var2.B0.setLayoutParams(layoutParams);
                nl9Var2.B0.setVisibility(0);
                nl9Var2.C0 = true;
                nl9Var2.E0 = f0 + nl9Var2.U0;
                tk9 R22 = nl9Var2.Q.R2();
                if (R22 != null) {
                    gl.u1(R22);
                }
                nl9Var2.d0();
                nl9Var2.c0.j(uz1.d, true);
                return;
            case 7:
                hx5 hx5Var = nl9Var.y0;
                if (hx5Var != null) {
                    hx5Var.v();
                    nl9Var.y0 = null;
                }
                final hx5 K = hx5.K(nl9Var, view);
                K.b0 = true;
                xk0 S2 = nl9Var.Q.S2();
                if (S2 != null && S2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, ue6.M0(2131753984, null), new uk9(nl9Var, S2, (byte) 6));
                if (S2 != null && S2.b() && !S2.a() && !S2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, ue6.M0(2131753990, null), new uk9(nl9Var, S2, (byte) 7));
                if (S2 != null && S2.b() && !S2.a() && S2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, ue6.M0(2131753987, null), new uk9(nl9Var, S2, (byte) 8));
                if (S2 != null && S2.b() && S2.a() && !S2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, ue6.M0(2131753989, null), new uk9(nl9Var, S2, (byte) 9));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = ue6.M0(2131753972, null);
                en9 en9Var = nl9Var.Q;
                Objects.requireNonNull(en9Var);
                K.i(z5, 2131231559, null, M0, new o82(en9Var, (byte) 1));
                boolean n2 = nl9Var.Q.n2();
                boolean q2 = nl9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(2131231572, ue6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                hx5 hx5Var2 = K;
                                nl9 nl9Var3 = nl9Var;
                                switch (b2) {
                                    case 0:
                                        nl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        return;
                                    default:
                                        nl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(2131231573, ue6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                hx5 hx5Var2 = K;
                                nl9 nl9Var3 = nl9Var;
                                switch (b2) {
                                    case 0:
                                        nl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        return;
                                    default:
                                        nl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                nl9Var.y0 = K;
                return;
            case 8:
                hx5 hx5Var2 = nl9Var.y0;
                if (hx5Var2 != null) {
                    hx5Var2.v();
                    nl9Var.y0 = null;
                }
                en9 en9Var2 = nl9Var.Q;
                nq9 nq9Var = en9Var2.q4;
                if (nq9Var == null && (T2 = en9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = nl9Var.Q.findFocus();
                    if ((findFocus instanceof tk9) && (q = T2.q((tk9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        nl9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        nq9Var = T2;
                    }
                }
                if (nq9Var != null && nq9Var.getModel() != null && !nq9Var.I.isEmpty()) {
                    nl9Var.Q.N4(nq9Var);
                    return;
                } else {
                    nl9Var.Q.T1(ar9.t(2, 2));
                    return;
                }
            case 9:
                hx5 hx5Var3 = nl9Var.y0;
                if (hx5Var3 != null) {
                    hx5Var3.v();
                    nl9Var.y0 = null;
                }
                xk0 S22 = nl9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = nl9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                w82.o0(parentActivity, str, new z55(nl9Var, pageblockmath, (byte) 28), nl9Var.getResourceProvider());
                return;
            case 10:
                nl9Var.u0();
                z97 z97Var = nl9Var.P0;
                if (z97Var != null) {
                    z97Var.f(true);
                    nl9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                nl9Var.Q.j4 = null;
                nl9Var.p0(90, 0);
                return;
            case 12:
                nl9Var.Q.Z4();
                nl9Var.C0();
                return;
            case 13:
                nl9Var.Q.f4(view);
                return;
            case 14:
                nl9Var.Q.g4();
                return;
            case 15:
                nl9Var.Q.d4();
                return;
            default:
                nl9Var.Q.h4();
                return;
        }
    }
}
