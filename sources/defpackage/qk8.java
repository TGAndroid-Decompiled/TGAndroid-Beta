package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qk8 implements Runnable {
    public final byte a;
    public final jm8 b;

    public qk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.b0(true);
                return;
            case 1:
                jm8Var.R0(false);
                cq7.g1().edit().putInt("taptostorysoundhint", cq7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                jm8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!jm8Var.n0.K0) {
                    jm8Var.d3 = null;
                    if (jm8Var.l0 == null) {
                        ss5 ss5Var = new ss5(jm8Var.getContext(), 3);
                        ss5Var.p(1.0f, -22.0f);
                        jm8Var.l0 = ss5Var;
                        ss5Var.i(mr2.p(mr2.f(0.13f, -16777216, -1), 240));
                        ss5 ss5Var2 = jm8Var.l0;
                        ss5Var2.b0 = false;
                        ss5Var2.v(uo6.M0(2131745963, null));
                        jm8Var.l0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
                        ql8 ql8Var = jm8Var.G0;
                        ss5 ss5Var3 = jm8Var.l0;
                        if (jm8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ql8Var.addView(ss5Var3, eff.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    jm8Var.l0.y();
                    xwa.I(true);
                    return;
                }
                return;
            case 4:
                jm8Var.E0();
                return;
            case 5:
                ((evb) jm8Var.u1).b(true);
                return;
            case 6:
                jm8Var.B0();
                return;
            case 7:
                jm8Var.o3 = 0L;
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null) {
                    dl8Var.R(true);
                    jm8Var.F1.R2();
                    jm8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = cn.X(jm8Var.getContext());
                if (X != null) {
                    vk8 vk8Var = new vk8(jm8Var, X, (byte) 1);
                    nvb nvbVar = ((evb) jm8Var.u1).d;
                    mvb mvbVar = nvbVar.D0;
                    if (mvbVar != null) {
                        z = mvbVar.release(vk8Var);
                        nvbVar.D0 = null;
                    }
                    if (!z) {
                        cn.h3(vk8Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                nvb nvbVar2 = ((evb) jm8Var.u1).d;
                nvbVar2.l1 = false;
                nvbVar2.U();
                return;
            case 10:
                jm8Var.y0(null);
                return;
            case 11:
                nvb nvbVar3 = jm8Var.n0;
                if (nvbVar3 != null) {
                    nvbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                jm8Var.x3 = true;
                jm8Var.setActive(false);
                return;
        }
    }
}
