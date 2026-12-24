package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class rx9 implements View.OnClickListener {
    public final byte a;
    public final ly9 b;

    public rx9(ly9 ly9Var, byte b) {
        this.a = b;
        this.b = ly9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        j3a V2;
        m3a q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                ly9Var.w0();
                return;
            case 1:
                ly9Var.D0();
                return;
            case 2:
                if (!ly9Var.T.J2()) {
                    ly9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                py9 py9Var = ly9Var.T.U3;
                if (py9Var != null) {
                    py9Var.k();
                    return;
                }
                return;
            case 4:
                py9 py9Var2 = ly9Var.T.U3;
                if (py9Var2 != null) {
                    py9Var2.i();
                    return;
                }
                return;
            case 5:
                ly9Var.s0();
                return;
            case 6:
                ly9 ly9Var2 = this.b;
                if (ly9Var2.F0) {
                    ly9Var2.o0(true);
                    px9 T2 = ly9Var2.T.T2();
                    if (T2 != null) {
                        T2.P();
                        cn.I3(T2);
                        return;
                    }
                    return;
                }
                if (ly9Var2.E0 == null) {
                    p94 p94Var = new p94(ly9Var2, true, false, false, ly9Var2.getParentActivity(), true, null, ly9Var2.S, true, ly9Var2.getResourceProvider(), false, false);
                    ly9Var2.E0 = p94Var;
                    p94Var.setVisibility(8);
                    p94 p94Var2 = ly9Var2.E0;
                    p94Var2.z2 = false;
                    p94Var2.setDelegate(new dy9(ly9Var2));
                    int indexOfChild = ly9Var2.S.indexOfChild(ly9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = ly9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = mgf.e(-1, ly9Var2.n0(), 87);
                    e.bottomMargin = ly9Var2.X0;
                    ly9Var2.S.addView(ly9Var2.E0, indexOfChild, e);
                }
                int n0 = ly9Var2.n0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ly9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = mgf.e(-1, n0, 87);
                } else {
                    layoutParams.height = n0;
                }
                layoutParams.bottomMargin = ly9Var2.X0;
                ly9Var2.E0.setLayoutParams(layoutParams);
                ly9Var2.E0.setVisibility(0);
                ly9Var2.F0 = true;
                ly9Var2.H0 = n0 + ly9Var2.X0;
                px9 T22 = ly9Var2.T.T2();
                if (T22 != null) {
                    cn.x1(T22);
                }
                ly9Var2.l0();
                ly9Var2.f0.j(m22.d, true);
                return;
            case 7:
                g76 g76Var = ly9Var.B0;
                if (g76Var != null) {
                    g76Var.v();
                    ly9Var.B0 = null;
                }
                final g76 K = g76.K(ly9Var, view);
                K.h0 = true;
                nn0 U2 = ly9Var.T.U2();
                if (U2 != null && U2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231075, null, xo6.M0(2131753952, null), new qx9(ly9Var, U2, (byte) 6));
                if (U2 != null && U2.b() && !U2.a() && !U2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231574, null, xo6.M0(2131753958, null), new qx9(ly9Var, U2, (byte) 7));
                if (U2 != null && U2.b() && !U2.a() && U2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231586, null, xo6.M0(2131753955, null), new qx9(ly9Var, U2, (byte) 8));
                if (U2 != null && U2.b() && U2.a() && !U2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231607, null, xo6.M0(2131753957, null), new qx9(ly9Var, U2, (byte) 9));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = xo6.M0(2131753940, null);
                b0a b0aVar = ly9Var.T;
                Objects.requireNonNull(b0aVar);
                K.i(z5, 2131231562, null, M0, new ib2(b0aVar, (byte) 1));
                boolean p2 = ly9Var.T.p2();
                boolean s2 = ly9Var.T.s2();
                if (p2 || s2) {
                    K.k();
                    if (p2) {
                        K.b(2131231575, xo6.M0(2131753966, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g76 g76Var2 = K;
                                ly9 ly9Var3 = ly9Var;
                                switch (b2) {
                                    case 0:
                                        ly9Var3.T.v3(false);
                                        g76Var2.v();
                                        return;
                                    default:
                                        ly9Var3.T.v3(true);
                                        g76Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (s2) {
                        K.b(2131231576, xo6.M0(2131753951, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                g76 g76Var2 = K;
                                ly9 ly9Var3 = ly9Var;
                                switch (b2) {
                                    case 0:
                                        ly9Var3.T.v3(false);
                                        g76Var2.v();
                                        return;
                                    default:
                                        ly9Var3.T.v3(true);
                                        g76Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                ly9Var.B0 = K;
                return;
            case 8:
                g76 g76Var2 = ly9Var.B0;
                if (g76Var2 != null) {
                    g76Var2.v();
                    ly9Var.B0 = null;
                }
                b0a b0aVar2 = ly9Var.T;
                j3a j3aVar = b0aVar2.t4;
                if (j3aVar == null && (V2 = b0aVar2.V2()) != null && V2.getModel() != null) {
                    View findFocus = ly9Var.T.findFocus();
                    if ((findFocus instanceof px9) && (q = V2.q((px9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ly9Var.T.j2(V2);
                        if (V2.L.add(pagetablecell)) {
                            V2.w.invalidate();
                            V2.v();
                        }
                        j3aVar = V2;
                    }
                }
                if (j3aVar != null && j3aVar.getModel() != null && !j3aVar.L.isEmpty()) {
                    ly9Var.T.P4(j3aVar);
                    return;
                } else {
                    ly9Var.T.V1(w3a.t(2, 2));
                    return;
                }
            case 9:
                g76 g76Var3 = ly9Var.B0;
                if (g76Var3 != null) {
                    g76Var3.v();
                    ly9Var.B0 = null;
                }
                nn0 U22 = ly9Var.T.U2();
                if (U22 != null) {
                    TL_iv.PageBlock pageBlock = U22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = ly9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                qb2.o0(parentActivity, str, new vh9(ly9Var, pageblockmath, (byte) 4), ly9Var.getResourceProvider());
                return;
            case 10:
                ly9Var.D0();
                fk7 fk7Var = ly9Var.S0;
                if (fk7Var != null) {
                    fk7Var.f(true);
                    ly9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                ly9Var.T.m4 = null;
                ly9Var.y0(90, 0);
                return;
            case 12:
                ly9Var.T.b5();
                ly9Var.L0();
                return;
            case 13:
                ly9Var.T.h4(view);
                return;
            case 14:
                ly9Var.T.i4();
                return;
            case 15:
                ly9Var.T.f4();
                return;
            default:
                ly9Var.T.j4();
                return;
        }
    }
}
