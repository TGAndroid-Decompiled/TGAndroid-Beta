package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class db8 implements Runnable {
    public final byte a;
    public final wc8 b;

    public db8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.j0(true);
                return;
            case 1:
                wc8Var.Z0(false);
                kh7.e1().edit().putInt("taptostorysoundhint", kh7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                wc8Var.d2.setVisibility(8);
                return;
            case 3:
                if (!wc8Var.D0.H0) {
                    wc8Var.t3 = null;
                    if (wc8Var.B0 == null) {
                        ok5 ok5Var = new ok5(wc8Var.getContext(), 3);
                        ok5Var.o(1.0f, -22.0f);
                        wc8Var.B0 = ok5Var;
                        ok5Var.i(mo2.o(mo2.f(0.13f, -16777216, -1), 240));
                        ok5 ok5Var2 = wc8Var.B0;
                        ok5Var2.V = false;
                        ok5Var2.u(ag6.M0(2131746073, null));
                        wc8Var.B0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), pl.M(1.0f));
                        dc8 dc8Var = wc8Var.W0;
                        ok5 ok5Var3 = wc8Var.B0;
                        if (wc8Var.r2) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        dc8Var.addView(ok5Var3, j0f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    wc8Var.B0.w();
                    tla.G(true);
                    return;
                }
                return;
            case 4:
                wc8Var.M0();
                return;
            case 5:
                ((ljb) wc8Var.K1).b(true);
                return;
            case 6:
                wc8Var.J0();
                return;
            case 7:
                wc8Var.E3 = 0L;
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.Q(true);
                    wc8Var.V1.H2();
                    wc8Var.j0(true);
                    return;
                }
                return;
            case 8:
                Activity X = pl.X(wc8Var.getContext());
                if (X != null) {
                    s38 s38Var = new s38(wc8Var, X, (byte) 15);
                    ujb ujbVar = ((ljb) wc8Var.K1).d;
                    tjb tjbVar = ujbVar.A0;
                    if (tjbVar != null) {
                        z = tjbVar.release(s38Var);
                        ujbVar.A0 = null;
                    }
                    if (!z) {
                        pl.f3(s38Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ujb ujbVar2 = ((ljb) wc8Var.K1).d;
                ujbVar2.i1 = false;
                ujbVar2.U();
                return;
            case 10:
                wc8Var.G0(null);
                return;
            case 11:
                ujb ujbVar3 = wc8Var.D0;
                if (ujbVar3 != null) {
                    ujbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                wc8Var.N3 = true;
                wc8Var.setActive(false);
                return;
        }
    }
}
