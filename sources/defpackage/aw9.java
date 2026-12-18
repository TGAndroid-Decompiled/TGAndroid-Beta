package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class aw9 implements View.OnClickListener {
    public final byte a;
    public final tw9 b;

    public aw9(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        t1a U2;
        w1a q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.v0();
                return;
            case 1:
                tw9Var.D0();
                return;
            case 2:
                if (!tw9Var.T.I2()) {
                    tw9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                xw9 xw9Var = tw9Var.T.V3;
                if (xw9Var != null) {
                    xw9Var.k();
                    return;
                }
                return;
            case 4:
                xw9 xw9Var2 = tw9Var.T.V3;
                if (xw9Var2 != null) {
                    xw9Var2.i();
                    return;
                }
                return;
            case 5:
                tw9Var.s0();
                return;
            case 6:
                tw9 tw9Var2 = this.b;
                if (tw9Var2.F0) {
                    tw9Var2.o0(true);
                    yv9 S2 = tw9Var2.T.S2();
                    if (S2 != null) {
                        S2.P();
                        cm.H3(S2);
                        return;
                    }
                    return;
                }
                if (tw9Var2.E0 == null) {
                    i84 i84Var = new i84(tw9Var2, true, false, false, tw9Var2.getParentActivity(), true, null, tw9Var2.S, true, tw9Var2.getResourceProvider(), false, false);
                    tw9Var2.E0 = i84Var;
                    i84Var.setVisibility(8);
                    i84 i84Var2 = tw9Var2.E0;
                    i84Var2.z2 = false;
                    i84Var2.setDelegate(new mw9(tw9Var2));
                    int indexOfChild = tw9Var2.S.indexOfChild(tw9Var2.e0);
                    if (indexOfChild < 0) {
                        indexOfChild = tw9Var2.S.getChildCount();
                    }
                    FrameLayout.LayoutParams e = zdf.e(-1, tw9Var2.n0(), 87);
                    e.bottomMargin = tw9Var2.X0;
                    tw9Var2.S.addView(tw9Var2.E0, indexOfChild, e);
                }
                int n0 = tw9Var2.n0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tw9Var2.E0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = zdf.e(-1, n0, 87);
                } else {
                    layoutParams.height = n0;
                }
                layoutParams.bottomMargin = tw9Var2.X0;
                tw9Var2.E0.setLayoutParams(layoutParams);
                tw9Var2.E0.setVisibility(0);
                tw9Var2.F0 = true;
                tw9Var2.H0 = n0 + tw9Var2.X0;
                yv9 S22 = tw9Var2.T.S2();
                if (S22 != null) {
                    cm.w1(S22);
                }
                tw9Var2.l0();
                tw9Var2.f0.j(p12.d, true);
                return;
            case 7:
                y56 y56Var = tw9Var.B0;
                if (y56Var != null) {
                    y56Var.v();
                    tw9Var.B0 = null;
                }
                final y56 K = y56.K(tw9Var, view);
                K.h0 = true;
                mm0 T2 = tw9Var.T.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, on6.M0(2131753984, null), new zv9(tw9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231573, null, on6.M0(2131753990, null), new zv9(tw9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231585, null, on6.M0(2131753987, null), new zv9(tw9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231606, null, on6.M0(2131753989, null), new zv9(tw9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = on6.M0(2131753972, null);
                ky9 ky9Var = tw9Var.T;
                Objects.requireNonNull(ky9Var);
                K.i(z5, 2131231561, null, M0, new la2(ky9Var, (byte) 1));
                boolean o2 = tw9Var.T.o2();
                boolean r2 = tw9Var.T.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231574, on6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                y56 y56Var2 = K;
                                tw9 tw9Var3 = tw9Var;
                                switch (b2) {
                                    case 0:
                                        tw9Var3.T.u3(false);
                                        y56Var2.v();
                                        return;
                                    default:
                                        tw9Var3.T.u3(true);
                                        y56Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231575, on6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                y56 y56Var2 = K;
                                tw9 tw9Var3 = tw9Var;
                                switch (b2) {
                                    case 0:
                                        tw9Var3.T.u3(false);
                                        y56Var2.v();
                                        return;
                                    default:
                                        tw9Var3.T.u3(true);
                                        y56Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                tw9Var.B0 = K;
                return;
            case 8:
                y56 y56Var2 = tw9Var.B0;
                if (y56Var2 != null) {
                    y56Var2.v();
                    tw9Var.B0 = null;
                }
                ky9 ky9Var2 = tw9Var.T;
                t1a t1aVar = ky9Var2.u4;
                if (t1aVar == null && (U2 = ky9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = tw9Var.T.findFocus();
                    if ((findFocus instanceof yv9) && (q = U2.q((yv9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        tw9Var.T.i2(U2);
                        if (U2.L.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        t1aVar = U2;
                    }
                }
                if (t1aVar != null && t1aVar.getModel() != null && !t1aVar.L.isEmpty()) {
                    tw9Var.T.O4(t1aVar);
                    return;
                } else {
                    tw9Var.T.U1(g2a.t(2, 2));
                    return;
                }
            case 9:
                y56 y56Var3 = tw9Var.B0;
                if (y56Var3 != null) {
                    y56Var3.v();
                    tw9Var.B0 = null;
                }
                mm0 T22 = tw9Var.T.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = tw9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                ta2.o0(parentActivity, str, new tv9(tw9Var, pageblockmath, (byte) 1), tw9Var.getResourceProvider());
                return;
            case 10:
                tw9Var.D0();
                ui7 ui7Var = tw9Var.S0;
                if (ui7Var != null) {
                    ui7Var.f(true);
                    tw9Var.S0 = null;
                    return;
                }
                return;
            case 11:
                tw9Var.T.n4 = null;
                tw9Var.x0(90, 0);
                return;
            case 12:
                tw9Var.T.a5();
                tw9Var.L0();
                return;
            case 13:
                tw9Var.T.g4(view);
                return;
            case 14:
                tw9Var.T.h4();
                return;
            case 15:
                tw9Var.T.e4();
                return;
            default:
                tw9Var.T.i4();
                return;
        }
    }
}
