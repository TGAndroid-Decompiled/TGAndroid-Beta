package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.tgnet.tl.TL_iv;
public final class gn9 implements View.OnClickListener {
    public final byte a;
    public final yn9 b;

    public gn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ws9 U2;
        zs9 q;
        String str;
        byte b = this.a;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.o0();
                return;
            case 1:
                yn9Var.v0();
                return;
            case 2:
                if (!yn9Var.Q.I2()) {
                    yn9Var.finishFragment();
                    return;
                }
                return;
            case 3:
                co9 co9Var = yn9Var.Q.S3;
                if (co9Var != null) {
                    co9Var.k();
                    return;
                }
                return;
            case 4:
                co9 co9Var2 = yn9Var.Q.S3;
                if (co9Var2 != null) {
                    co9Var2.i();
                    return;
                }
                return;
            case 5:
                yn9Var.l0();
                return;
            case 6:
                yn9 yn9Var2 = this.b;
                if (yn9Var2.C0) {
                    yn9Var2.h0(true);
                    en9 S2 = yn9Var2.Q.S2();
                    if (S2 != null) {
                        S2.P();
                        ul.G3(S2);
                        return;
                    }
                    return;
                }
                if (yn9Var2.B0 == null) {
                    w44 w44Var = new w44(yn9Var2, true, false, false, yn9Var2.getParentActivity(), true, null, yn9Var2.P, true, yn9Var2.getResourceProvider(), false, false);
                    yn9Var2.B0 = w44Var;
                    w44Var.setVisibility(8);
                    w44 w44Var2 = yn9Var2.B0;
                    w44Var2.x2 = false;
                    w44Var2.setDelegate(new rn9(yn9Var2));
                    int indexOfChild = yn9Var2.P.indexOfChild(yn9Var2.b0);
                    if (indexOfChild < 0) {
                        indexOfChild = yn9Var2.P.getChildCount();
                    }
                    FrameLayout.LayoutParams e = n0f.e(-1, yn9Var2.g0(), 87);
                    e.bottomMargin = yn9Var2.U0;
                    yn9Var2.P.addView(yn9Var2.B0, indexOfChild, e);
                }
                int g0 = yn9Var2.g0();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yn9Var2.B0.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = n0f.e(-1, g0, 87);
                } else {
                    layoutParams.height = g0;
                }
                layoutParams.bottomMargin = yn9Var2.U0;
                yn9Var2.B0.setLayoutParams(layoutParams);
                yn9Var2.B0.setVisibility(0);
                yn9Var2.C0 = true;
                yn9Var2.E0 = g0 + yn9Var2.U0;
                en9 S22 = yn9Var2.Q.S2();
                if (S22 != null) {
                    ul.v1(S22);
                }
                yn9Var2.e0();
                yn9Var2.c0.j(m02.d, true);
                return;
            case 7:
                sy5 sy5Var = yn9Var.y0;
                if (sy5Var != null) {
                    sy5Var.v();
                    yn9Var.y0 = null;
                }
                final sy5 K = sy5.K(yn9Var, view);
                K.h0 = true;
                ql0 T2 = yn9Var.Q.T2();
                if (T2 != null && T2.b()) {
                    z = false;
                } else {
                    z = true;
                }
                K.i(z, 2131231074, null, fg6.M0(2131753984, null), new fn9(yn9Var, T2, (byte) 6));
                if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                K.i(z2, 2131231571, null, fg6.M0(2131753990, null), new fn9(yn9Var, T2, (byte) 7));
                if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                K.i(z3, 2131231583, null, fg6.M0(2131753987, null), new fn9(yn9Var, T2, (byte) 8));
                if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                K.i(z4, 2131231604, null, fg6.M0(2131753989, null), new fn9(yn9Var, T2, (byte) 9));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                String M0 = fg6.M0(2131753972, null);
                op9 op9Var = yn9Var.Q;
                Objects.requireNonNull(op9Var);
                K.i(z5, 2131231559, null, M0, new g92(op9Var, (byte) 1));
                boolean o2 = yn9Var.Q.o2();
                boolean r2 = yn9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(2131231572, fg6.M0(2131753998, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                sy5 sy5Var2 = K;
                                yn9 yn9Var3 = yn9Var;
                                switch (b2) {
                                    case 0:
                                        yn9Var3.Q.u3(false);
                                        sy5Var2.v();
                                        return;
                                    default:
                                        yn9Var3.Q.u3(true);
                                        sy5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(2131231573, fg6.M0(2131753983, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                sy5 sy5Var2 = K;
                                yn9 yn9Var3 = yn9Var;
                                switch (b2) {
                                    case 0:
                                        yn9Var3.Q.u3(false);
                                        sy5Var2.v();
                                        return;
                                    default:
                                        yn9Var3.Q.u3(true);
                                        sy5Var2.v();
                                        return;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                yn9Var.y0 = K;
                return;
            case 8:
                sy5 sy5Var2 = yn9Var.y0;
                if (sy5Var2 != null) {
                    sy5Var2.v();
                    yn9Var.y0 = null;
                }
                op9 op9Var2 = yn9Var.Q;
                ws9 ws9Var = op9Var2.r4;
                if (ws9Var == null && (U2 = op9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = yn9Var.Q.findFocus();
                    if ((findFocus instanceof en9) && (q = U2.q((en9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        yn9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        ws9Var = U2;
                    }
                }
                if (ws9Var != null && ws9Var.getModel() != null && !ws9Var.I.isEmpty()) {
                    yn9Var.Q.O4(ws9Var);
                    return;
                } else {
                    yn9Var.Q.U1(kt9.t(2, 2));
                    return;
                }
            case 9:
                sy5 sy5Var3 = yn9Var.y0;
                if (sy5Var3 != null) {
                    sy5Var3.v();
                    yn9Var.y0 = null;
                }
                ql0 T22 = yn9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                Activity parentActivity = yn9Var.getParentActivity();
                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                    str = pageblockmath.source;
                } else {
                    str = "";
                }
                o92.o0(parentActivity, str, new j75(yn9Var, pageblockmath, (byte) 28), yn9Var.getResourceProvider());
                return;
            case 10:
                yn9Var.v0();
                kb7 kb7Var = yn9Var.P0;
                if (kb7Var != null) {
                    kb7Var.f(true);
                    yn9Var.P0 = null;
                    return;
                }
                return;
            case 11:
                yn9Var.Q.k4 = null;
                yn9Var.q0(90, 0);
                return;
            case 12:
                yn9Var.Q.a5();
                yn9Var.D0();
                return;
            case 13:
                yn9Var.Q.g4(view);
                return;
            case 14:
                yn9Var.Q.h4();
                return;
            case 15:
                yn9Var.Q.e4();
                return;
            default:
                yn9Var.Q.i4();
                return;
        }
    }
}
