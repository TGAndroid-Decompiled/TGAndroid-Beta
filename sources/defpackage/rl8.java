package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class rl8 implements Runnable {
    public final byte a;
    public final jn8 b;

    public rl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.b0(true);
                return;
            case 1:
                jn8Var.R0(false);
                pq7.f1().edit().putInt("taptostorysoundhint", pq7.f1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                jn8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!jn8Var.n0.K0) {
                    jn8Var.d3 = null;
                    if (jn8Var.l0 == null) {
                        ws5 ws5Var = new ws5(jn8Var.getContext(), 3);
                        ws5Var.p(1.0f, -22.0f);
                        jn8Var.l0 = ws5Var;
                        ws5Var.i(or2.p(or2.f(0.13f, -16777216, -1), 240));
                        ws5 ws5Var2 = jn8Var.l0;
                        ws5Var2.b0 = false;
                        ws5Var2.v(xo6.M0(2131745960, null));
                        jn8Var.l0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
                        qm8 qm8Var = jn8Var.G0;
                        ws5 ws5Var3 = jn8Var.l0;
                        if (jn8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        qm8Var.addView(ws5Var3, mgf.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    jn8Var.l0.y();
                    yxa.I(true);
                    return;
                }
                return;
            case 4:
                jn8Var.E0();
                return;
            case 5:
                ((cwb) jn8Var.u1).b(true);
                return;
            case 6:
                jn8Var.B0();
                return;
            case 7:
                jn8Var.o3 = 0L;
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.R(true);
                    jn8Var.F1.Q2();
                    jn8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = cn.X(jn8Var.getContext());
                if (X != null) {
                    bj8 bj8Var = new bj8(jn8Var, X, (byte) 4);
                    lwb lwbVar = ((cwb) jn8Var.u1).d;
                    kwb kwbVar = lwbVar.D0;
                    if (kwbVar != null) {
                        z = kwbVar.release(bj8Var);
                        lwbVar.D0 = null;
                    }
                    if (!z) {
                        cn.h3(bj8Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                lwb lwbVar2 = ((cwb) jn8Var.u1).d;
                lwbVar2.l1 = false;
                lwbVar2.U();
                return;
            case 10:
                jn8Var.y0(null);
                return;
            case 11:
                lwb lwbVar3 = jn8Var.n0;
                if (lwbVar3 != null) {
                    lwbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                jn8Var.x3 = true;
                jn8Var.setActive(false);
                return;
        }
    }
}
