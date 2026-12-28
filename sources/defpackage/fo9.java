package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class fo9 implements View.OnClickListener {
    public final byte a;
    public final xo9 b;

    public fo9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ut9 W2;
        xt9 q;
        String str;
        byte b = this.a;
        qhc qhcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        qhcVar = null;
        final xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.w0();
                return;
            case 1:
                xo9Var.D0();
                return;
            case 2:
                if (!xo9Var.T.K2()) {
                    xo9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                bp9 bp9Var = xo9Var.T.U3;
                if (bp9Var != null) {
                    bp9Var.k();
                    return;
                }
                return;
            case 4:
                bp9 bp9Var2 = xo9Var.T.U3;
                if (bp9Var2 != null) {
                    bp9Var2.i();
                    return;
                }
                return;
            case 5:
                xo9Var.t0();
                return;
            case 6:
                xo9 xo9Var2 = this.b;
                if (xo9Var2.F0) {
                    xo9Var2.p0(true);
                    do9 U2 = xo9Var2.T.U2();
                    if (U2 != null) {
                        U2.P();
                        nm.J3(U2);
                        return;
                    }
                    return;
                }
                if (xo9Var2.E0 == null) {
                    t54 t54Var = new t54(xo9Var2, true, false, false, xo9Var2.getParentActivity(), true, null, xo9Var2.S, true, xo9Var2.getResourceProvider(), false, false);
                    xo9Var2.E0 = t54Var;
                    t54Var.setVisibility(8);
                    t54 t54Var2 = xo9Var2.E0;
                    t54Var2.z2 = false;
                    t54Var2.setDelegate(new qo9(xo9Var2));
                    int indexOfChild = xo9Var2.S.indexOfChild(xo9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = xo9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = nqh.e(-1, xo9Var2.o0(), 87);
                    e.bottomMargin = xo9Var2.X0;
                    xo9Var2.S.addView(xo9Var2.E0, indexOfChild, e);
                }
                int o0 = xo9Var2.o0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xo9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = nqh.e(-1, o0, 87);
                } else {
                    layoutParams.height = o0;
                }
                layoutParams.bottomMargin = xo9Var2.X0;
                xo9Var2.E0.setLayoutParams(layoutParams);
                xo9Var2.E0.setVisibility(0);
                xo9Var2.F0 = true;
                xo9Var2.H0 = o0 + xo9Var2.X0;
                do9 U22 = xo9Var2.T.U2();
                if (U22 != null) {
                    nm.x1(U22);
                }
                xo9Var2.m0();
                xo9Var2.f0.j(k02.d, true);
                return;
            case 7:
                g16 g16Var = xo9Var.B0;
                if (g16Var != null) {
                    g16Var.v();
                    xo9Var.B0 = null;
                }
                final g16 K = g16.K(xo9Var, view);
                K.h0 = true;
                nm0 V2 = xo9Var.T.V2();
                if (V2 != null && V2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, ki6.M0(2131753952, null), new eo9(xo9Var, V2, (byte) 6));
                if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, ki6.M0(2131753958, null), new eo9(xo9Var, V2, (byte) 7));
                if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, ki6.M0(2131753955, null), new eo9(xo9Var, V2, (byte) 8));
                if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, ki6.M0(2131753957, null), new eo9(xo9Var, V2, (byte) 9));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = ki6.M0(2131753940, null);
                mq9 mq9Var = xo9Var.T;
                Objects.requireNonNull(mq9Var);
                K.i(z5, 2131231562, null, M0, new b92(mq9Var, (byte) 1));
                boolean q2 = xo9Var.T.q2();
                boolean t2 = xo9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(2131231575, ki6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g16 g16Var2 = K;
                                xo9 xo9Var3 = xo9Var;
                                switch (b2) {
                                    case 0:
                                        xo9Var3.T.w3(false);
                                        g16Var2.v();
                                        return;
                                    default:
                                        xo9Var3.T.w3(true);
                                        g16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(2131231576, ki6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g16 g16Var2 = K;
                                xo9 xo9Var3 = xo9Var;
                                switch (b2) {
                                    case 0:
                                        xo9Var3.T.w3(false);
                                        g16Var2.v();
                                        return;
                                    default:
                                        xo9Var3.T.w3(true);
                                        g16Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                xo9Var.B0 = K;
                return;
            case 8:
                g16 g16Var2 = xo9Var.B0;
                if (g16Var2 != null) {
                    g16Var2.v();
                    xo9Var.B0 = null;
                }
                mq9 mq9Var2 = xo9Var.T;
                ut9 ut9Var = mq9Var2.t4;
                if (ut9Var == null && (W2 = mq9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = xo9Var.T.findFocus();
                    if ((findFocus instanceof do9) && (q = W2.q((do9) findFocus)) != null) {
                        qhcVar = q.b;
                    }
                    if (qhcVar != null) {
                        xo9Var.T.k2(W2);
                        if (W2.L.add(qhcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        ut9Var = W2;
                    }
                }
                if (ut9Var != null && ut9Var.getModel() != null && !ut9Var.L.isEmpty()) {
                    xo9Var.T.Q4(ut9Var);
                    return;
                } else {
                    xo9Var.T.W1(hu9.t(2, 2));
                    return;
                }
            case 9:
                g16 g16Var3 = xo9Var.B0;
                if (g16Var3 != null) {
                    g16Var3.v();
                    xo9Var.B0 = null;
                }
                nm0 V22 = xo9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = xo9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                h92.p0(parentActivity, str, new jl9(xo9Var, pageblockmath, (byte) 3), xo9Var.getResourceProvider());
                return;
            case 10:
                xo9Var.D0();
                vc7 vc7Var = xo9Var.S0;
                if (vc7Var != null) {
                    vc7Var.f(true);
                    xo9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                xo9Var.T.m4 = null;
                xo9Var.y0(90, 0);
                return;
            case 12:
                xo9Var.T.c5();
                xo9Var.L0();
                return;
            case 13:
                xo9Var.T.i4(view);
                return;
            case 14:
                xo9Var.T.j4();
                return;
            case 15:
                xo9Var.T.g4();
                return;
            default:
                xo9Var.T.k4();
                return;
        }
    }
}
