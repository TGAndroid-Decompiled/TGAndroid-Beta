package defpackage;

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;
public final class od8 implements Runnable {
    public final byte a;
    public final hf8 b;

    public od8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        boolean z = false;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.b0(true);
                return;
            case 1:
                hf8Var.R0(false);
                oj7.e1().edit().putInt("taptostorysoundhint", oj7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                return;
            case 2:
                hf8Var.K1.setVisibility(8);
                return;
            case 3:
                if (!hf8Var.k0.H0) {
                    hf8Var.a3 = null;
                    if (hf8Var.i0 == null) {
                        xm5 xm5Var = new xm5(hf8Var.getContext(), 3);
                        xm5Var.o(1.0f, -22.0f);
                        hf8Var.i0 = xm5Var;
                        xm5Var.i(hp2.o(hp2.f(0.13f, -16777216, -1), 240));
                        xm5 xm5Var2 = hf8Var.i0;
                        xm5Var2.V = false;
                        xm5Var2.u(ki6.M0(2131746041, null));
                        hf8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        ne8 ne8Var = hf8Var.D0;
                        xm5 xm5Var3 = hf8Var.i0;
                        if (hf8Var.Y1) {
                            f = 0.0f;
                        } else {
                            f = 56.0f;
                        }
                        ne8Var.addView(xm5Var3, l3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, f));
                    }
                    hf8Var.i0.w();
                    joa.G(true);
                    return;
                }
                return;
            case 4:
                hf8Var.E0();
                return;
            case 5:
                ((jmb) hf8Var.r1).b(true);
                return;
            case 6:
                hf8Var.B0();
                return;
            case 7:
                hf8Var.l3 = 0L;
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.Q(true);
                    hf8Var.C1.H2();
                    hf8Var.b0(true);
                    return;
                }
                return;
            case 8:
                Activity X = bm.X(hf8Var.getContext());
                if (X != null) {
                    k28 k28Var = new k28(hf8Var, X, (byte) 19);
                    smb smbVar = ((jmb) hf8Var.r1).d;
                    rmb rmbVar = smbVar.A0;
                    if (rmbVar != null) {
                        z = rmbVar.release(k28Var);
                        smbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(k28Var, 80L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                smb smbVar2 = ((jmb) hf8Var.r1).d;
                smbVar2.i1 = false;
                smbVar2.U();
                return;
            case 10:
                hf8Var.y0(null);
                return;
            case 11:
                smb smbVar3 = hf8Var.k0;
                if (smbVar3 != null) {
                    smbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            default:
                hf8Var.u3 = true;
                hf8Var.setActive(false);
                return;
        }
    }
}
