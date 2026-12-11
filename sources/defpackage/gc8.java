package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class gc8 implements Runnable {
    public final byte a;
    public final zd8 b;

    public gc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.b0(true);
                return;
            case 1:
                zd8Var.R0(false);
                li7.e1().edit().putInt("taptostorysoundhint", li7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                zd8Var.J1.setVisibility(8);
                return;
            case 3:
                if (!zd8Var.j0.H0) {
                    zd8Var.Z2 = null;
                    if (zd8Var.h0 == null) {
                        xl5 xl5Var = new xl5(zd8Var.getContext(), 3);
                        xl5Var.o(1.0f, -22.0f);
                        zd8Var.h0 = xl5Var;
                        xl5Var.i(vo2.o(vo2.f(0.13f, -16777216, -1), 240));
                        xl5 xl5Var2 = zd8Var.h0;
                        xl5Var2.V = false;
                        xl5Var2.u(jh6.M0(2131746057, null));
                        zd8Var.h0.setPadding(am.M(8.0f), 0, am.M(8.0f), am.M(1.0f));
                        fd8 fd8Var = zd8Var.C0;
                        xl5 xl5Var3 = zd8Var.h0;
                        if (zd8Var.X1) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        fd8Var.addView(xl5Var3, b1f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    zd8Var.h0.w();
                    uma.G(true);
                    return;
                }
                return;
            case 4:
                zd8Var.E0();
                return;
            case 5:
                ((lkb) zd8Var.q1).b(true);
                return;
            case 6:
                zd8Var.B0();
                return;
            case 7:
                zd8Var.k3 = 0L;
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null) {
                    sc8Var.Q(true);
                    zd8Var.B1.I2();
                    zd8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = am.X(zd8Var.getContext());
                if (X != null) {
                    m38 m38Var = new m38(zd8Var, X, (byte) 18);
                    ukb ukbVar = ((lkb) zd8Var.q1).d;
                    tkb tkbVar = ukbVar.A0;
                    if (tkbVar != null) {
                        z = tkbVar.release(m38Var);
                        ukbVar.A0 = null;
                    }
                    if (!z) {
                        am.g3(m38Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ukb ukbVar2 = ((lkb) zd8Var.q1).d;
                ukbVar2.i1 = false;
                ukbVar2.U();
                return;
            case 10:
                zd8Var.y0(null);
                return;
            case 11:
                ukb ukbVar3 = zd8Var.j0;
                if (ukbVar3 != null) {
                    ukbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                zd8Var.t3 = true;
                zd8Var.setActive(false);
                return;
        }
    }
}
