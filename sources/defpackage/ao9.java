package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class ao9 implements View.OnClickListener {
    public final byte a;
    public final so9 b;

    public ao9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rt9 U2;
        ut9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.o0();
                return;
            case 1:
                so9Var.v0();
                return;
            case 2:
                if (!so9Var.Q.I2()) {
                    so9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                wo9 wo9Var = so9Var.Q.S3;
                if (wo9Var != null) {
                    wo9Var.k();
                    return;
                }
                return;
            case 4:
                wo9 wo9Var2 = so9Var.Q.S3;
                if (wo9Var2 != null) {
                    wo9Var2.i();
                    return;
                }
                return;
            case 5:
                so9Var.l0();
                return;
            case 6:
                so9 so9Var2 = this.b;
                if (so9Var2.C0) {
                    so9Var2.h0(true);
                    yn9 S2 = so9Var2.Q.S2();
                    if (S2 != null) {
                        S2.P();
                        bm.H3(S2);
                        return;
                    }
                    return;
                }
                if (so9Var2.B0 == null) {
                    a54 a54Var = new a54(so9Var2, true, false, false, so9Var2.getParentActivity(), true, null, so9Var2.P, true, so9Var2.getResourceProvider(), false, false);
                    so9Var2.B0 = a54Var;
                    a54Var.setVisibility(8);
                    a54 a54Var2 = so9Var2.B0;
                    a54Var2.x2 = false;
                    a54Var2.setDelegate(new lo9(so9Var2));
                    int indexOfChild = so9Var2.P.indexOfChild(so9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = so9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = k1f.e(-1, so9Var2.g0(), 87);
                    e.bottomMargin = so9Var2.U0;
                    so9Var2.P.addView(so9Var2.B0, indexOfChild, e);
                }
                int g0 = so9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) so9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = k1f.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = so9Var2.U0;
                so9Var2.B0.setLayoutParams(layoutParams);
                so9Var2.B0.setVisibility(0);
                so9Var2.C0 = true;
                so9Var2.E0 = g0 + so9Var2.U0;
                yn9 S22 = so9Var2.Q.S2();
                if (S22 != null) {
                    bm.w1(S22);
                }
                so9Var2.e0();
                so9Var2.c0.j(q02.d, true);
                return;
            case 7:
                wz5 wz5Var = so9Var.y0;
                if (wz5Var != null) {
                    wz5Var.v();
                    so9Var.y0 = null;
                }
                final wz5 K = wz5.K(so9Var, view);
                K.h0 = true;
                vl0 T2 = so9Var.Q.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, kh6.M0(2131753984, null), new zn9(so9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, kh6.M0(2131753990, null), new zn9(so9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, kh6.M0(2131753987, null), new zn9(so9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, kh6.M0(2131753989, null), new zn9(so9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = kh6.M0(2131753972, null);
                jq9 jq9Var = so9Var.Q;
                Objects.requireNonNull(jq9Var);
                K.i(z5, 2131231559, null, M0, new k92(jq9Var, (byte) 1));
                boolean o2 = so9Var.Q.o2();
                boolean r2 = so9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231572, kh6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                wz5 wz5Var2 = K;
                                so9 so9Var3 = so9Var;
                                switch (b2) {
                                    case 0:
                                        so9Var3.Q.u3(false);
                                        wz5Var2.v();
                                        return;
                                    default:
                                        so9Var3.Q.u3(true);
                                        wz5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231573, kh6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                wz5 wz5Var2 = K;
                                so9 so9Var3 = so9Var;
                                switch (b2) {
                                    case 0:
                                        so9Var3.Q.u3(false);
                                        wz5Var2.v();
                                        return;
                                    default:
                                        so9Var3.Q.u3(true);
                                        wz5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                so9Var.y0 = K;
                return;
            case 8:
                wz5 wz5Var2 = so9Var.y0;
                if (wz5Var2 != null) {
                    wz5Var2.v();
                    so9Var.y0 = null;
                }
                jq9 jq9Var2 = so9Var.Q;
                rt9 rt9Var = jq9Var2.r4;
                if (rt9Var == null && (U2 = jq9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = so9Var.Q.findFocus();
                    if ((findFocus instanceof yn9) && (q = U2.q((yn9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        so9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        rt9Var = U2;
                    }
                }
                if (rt9Var != null && rt9Var.getModel() != null && !rt9Var.I.isEmpty()) {
                    so9Var.Q.O4(rt9Var);
                    return;
                } else {
                    so9Var.Q.U1(fu9.t(2, 2));
                    return;
                }
            case 9:
                wz5 wz5Var3 = so9Var.y0;
                if (wz5Var3 != null) {
                    wz5Var3.v();
                    so9Var.y0 = null;
                }
                vl0 T22 = so9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = so9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                s92.o0(parentActivity, str, new u75(so9Var, pageblockmath, (byte) 29), so9Var.getResourceProvider());
                return;
            case 10:
                so9Var.v0();
                pc7 pc7Var = so9Var.P0;
                if (pc7Var != null) {
                    pc7Var.f(true);
                    so9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                so9Var.Q.k4 = null;
                so9Var.q0(90, 0);
                return;
            case 12:
                so9Var.Q.a5();
                so9Var.D0();
                return;
            case 13:
                so9Var.Q.g4(view);
                return;
            case 14:
                so9Var.Q.h4();
                return;
            case 15:
                so9Var.Q.e4();
                return;
            default:
                so9Var.Q.i4();
                return;
        }
    }
}
