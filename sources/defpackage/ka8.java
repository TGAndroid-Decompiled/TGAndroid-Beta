package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ka8 implements Runnable {
    public final byte a;
    public final xb8 b;

    public ka8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.b0(true);
                return;
            case 1:
                xb8Var.R0(false);
                gg7.g1().edit().putInt("taptostorysoundhint", gg7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                xb8Var.N1.setVisibility(8);
                return;
            case 3:
                if (!xb8Var.n0.K0) {
                    xb8Var.d3 = null;
                    if (xb8Var.l0 == null) {
                        wj5 wj5Var = new wj5(xb8Var.getContext(), 3);
                        wj5Var.p(1.0f, -22.0f);
                        xb8Var.l0 = wj5Var;
                        wj5Var.i(en2.p(en2.f(0.13f, -16777216, -1), 240));
                        wj5 wj5Var2 = xb8Var.l0;
                        wj5Var2.b0 = false;
                        wj5Var2.v(rf6.M0(2131745930, null));
                        xb8Var.l0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(1.0f));
                        eb8 eb8Var = xb8Var.G0;
                        wj5 wj5Var3 = xb8Var.l0;
                        if (xb8Var.b2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        eb8Var.addView(wj5Var3, g2i.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    xb8Var.l0.y();
                    oia.I(true);
                    return;
                }
                return;
            case 4:
                xb8Var.E0();
                return;
            case 5:
                ((web) xb8Var.u1).b(true);
                return;
            case 6:
                xb8Var.B0();
                return;
            case 7:
                xb8Var.o3 = 0L;
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.R(true);
                    xb8Var.F1.S2();
                    xb8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = pm.X(xb8Var.getContext());
                if (X != null) {
                    y78 y78Var = new y78(xb8Var, X, (byte) 6);
                    efb efbVar = ((web) xb8Var.u1).d;
                    dfb dfbVar = efbVar.D0;
                    if (dfbVar != null) {
                        z = dfbVar.release(y78Var);
                        efbVar.D0 = null;
                    }
                    if (!z) {
                        pm.i3(y78Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                efb efbVar2 = ((web) xb8Var.u1).d;
                efbVar2.l1 = false;
                efbVar2.U();
                return;
            case 10:
                xb8Var.y0(null);
                return;
            case 11:
                efb efbVar3 = xb8Var.n0;
                if (efbVar3 != null) {
                    efbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                xb8Var.x3 = true;
                xb8Var.setActive(false);
                return;
        }
    }
}
