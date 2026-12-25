package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class rw9 implements View.OnClickListener {
    public final byte a;
    public final kx9 b;

    public rw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        i2a W2;
        l2a q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.w0();
                return;
            case 1:
                kx9Var.D0();
                return;
            case 2:
                if (!kx9Var.T.K2()) {
                    kx9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                ox9 ox9Var = kx9Var.T.U3;
                if (ox9Var != null) {
                    ox9Var.k();
                    return;
                }
                return;
            case 4:
                ox9 ox9Var2 = kx9Var.T.U3;
                if (ox9Var2 != null) {
                    ox9Var2.i();
                    return;
                }
                return;
            case 5:
                kx9Var.s0();
                return;
            case 6:
                kx9 kx9Var2 = this.b;
                if (kx9Var2.F0) {
                    kx9Var2.o0(true);
                    pw9 U2 = kx9Var2.T.U2();
                    if (U2 != null) {
                        U2.P();
                        cn.I3(U2);
                        return;
                    }
                    return;
                }
                if (kx9Var2.E0 == null) {
                    n94 n94Var = new n94(kx9Var2, true, false, false, kx9Var2.getParentActivity(), true, null, kx9Var2.S, true, kx9Var2.getResourceProvider(), false, false);
                    kx9Var2.E0 = n94Var;
                    n94Var.setVisibility(8);
                    n94 n94Var2 = kx9Var2.E0;
                    n94Var2.z2 = false;
                    n94Var2.setDelegate(new dx9(kx9Var2));
                    int indexOfChild = kx9Var2.S.indexOfChild(kx9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = kx9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = eff.e(-1, kx9Var2.n0(), 87);
                    e.bottomMargin = kx9Var2.X0;
                    kx9Var2.S.addView(kx9Var2.E0, indexOfChild, e);
                }
                int n0 = kx9Var2.n0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kx9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = eff.e(-1, n0, 87);
                } else {
                    layoutParams.height = n0;
                }
                layoutParams.bottomMargin = kx9Var2.X0;
                kx9Var2.E0.setLayoutParams(layoutParams);
                kx9Var2.E0.setVisibility(0);
                kx9Var2.F0 = true;
                kx9Var2.H0 = n0 + kx9Var2.X0;
                pw9 U22 = kx9Var2.T.U2();
                if (U22 != null) {
                    cn.x1(U22);
                }
                kx9Var2.l0();
                kx9Var2.f0.j(k22.d, true);
                return;
            case 7:
                d76 d76Var = kx9Var.B0;
                if (d76Var != null) {
                    d76Var.v();
                    kx9Var.B0 = null;
                }
                final d76 K = d76.K(kx9Var, view);
                K.h0 = true;
                mn0 V2 = kx9Var.T.V2();
                if (V2 != null && V2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, uo6.M0(2131753952, null), new qw9(kx9Var, V2, (byte) 6));
                if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, uo6.M0(2131753958, null), new qw9(kx9Var, V2, (byte) 7));
                if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, uo6.M0(2131753955, null), new qw9(kx9Var, V2, (byte) 8));
                if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, uo6.M0(2131753957, null), new qw9(kx9Var, V2, (byte) 9));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = uo6.M0(2131753940, null);
                az9 az9Var = kx9Var.T;
                Objects.requireNonNull(az9Var);
                K.i(z5, 2131231562, null, M0, new gb2(az9Var, (byte) 1));
                boolean q2 = kx9Var.T.q2();
                boolean t2 = kx9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(2131231575, uo6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                d76 d76Var2 = K;
                                kx9 kx9Var3 = kx9Var;
                                switch (b2) {
                                    case 0:
                                        kx9Var3.T.w3(false);
                                        d76Var2.v();
                                        return;
                                    default:
                                        kx9Var3.T.w3(true);
                                        d76Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(2131231576, uo6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                d76 d76Var2 = K;
                                kx9 kx9Var3 = kx9Var;
                                switch (b2) {
                                    case 0:
                                        kx9Var3.T.w3(false);
                                        d76Var2.v();
                                        return;
                                    default:
                                        kx9Var3.T.w3(true);
                                        d76Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                kx9Var.B0 = K;
                return;
            case 8:
                d76 d76Var2 = kx9Var.B0;
                if (d76Var2 != null) {
                    d76Var2.v();
                    kx9Var.B0 = null;
                }
                az9 az9Var2 = kx9Var.T;
                i2a i2aVar = az9Var2.t4;
                if (i2aVar == null && (W2 = az9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = kx9Var.T.findFocus();
                    if ((findFocus instanceof pw9) && (q = W2.q((pw9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        kx9Var.T.k2(W2);
                        if (W2.L.add(pagetablecell)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        i2aVar = W2;
                    }
                }
                if (i2aVar != null && i2aVar.getModel() != null && !i2aVar.L.isEmpty()) {
                    kx9Var.T.Q4(i2aVar);
                    return;
                } else {
                    kx9Var.T.W1(v2a.t(2, 2));
                    return;
                }
            case 9:
                d76 d76Var3 = kx9Var.B0;
                if (d76Var3 != null) {
                    d76Var3.v();
                    kx9Var.B0 = null;
                }
                mn0 V22 = kx9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = kx9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                ob2.o0(parentActivity, str, new ut9(kx9Var, pageblockmath, (byte) 3), kx9Var.getResourceProvider());
                return;
            case 10:
                kx9Var.D0();
                qj7 qj7Var = kx9Var.S0;
                if (qj7Var != null) {
                    qj7Var.f(true);
                    kx9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                kx9Var.T.m4 = null;
                kx9Var.y0(90, 0);
                return;
            case 12:
                kx9Var.T.c5();
                kx9Var.L0();
                return;
            case 13:
                kx9Var.T.i4(view);
                return;
            case 14:
                kx9Var.T.j4();
                return;
            case 15:
                kx9Var.T.g4();
                return;
            default:
                kx9Var.T.k4();
                return;
        }
    }
}
