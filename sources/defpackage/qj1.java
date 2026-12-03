package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class qj1 implements Runnable {
    public final byte a;
    public final kk1 b;
    public final int c;

    public qj1(kk1 kk1Var, int i, byte b) {
        this.a = b;
        this.b = kk1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                l11.u(kk1Var.getContext(), qf6.M0(i, null));
                return;
            case 1:
                qj1 qj1Var = kk1Var.f1;
                wt0 wt0Var = kk1Var.O0;
                u31.e();
                if (kk1Var.D0.amount < ah7.s1(i).n4.A2.f()) {
                    kk1Var.M0 = true;
                    f = kk1Var.D0.amount;
                    kk1Var.N0 = f;
                } else {
                    kk1Var.M0 = false;
                    f = ah7.s1(i).n4.A2.f();
                    kk1Var.N0 = f;
                }
                kk1Var.L0 = true;
                wt0Var.setText(Long.toString(f));
                wt0Var.setSelection(wt0Var.getText().length());
                kk1Var.L0 = false;
                pl.r(qj1Var);
                qj1Var.run();
                return;
            default:
                qj1 qj1Var2 = kk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                zj1 zj1Var = kk1Var.G0;
                if (kk1Var.N0 <= 0 && kk1Var.B0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                zj1Var.setEnabled(z);
                if (currentTime < kk1Var.B0) {
                    zj1Var.i(qf6.M0(2131748110, null), true, true);
                    if (kk1Var.e1 == null) {
                        kk1Var.e1 = new SpannableStringBuilder("l");
                        no2 no2Var = new no2(2131231983, 0);
                        no2Var.n = 1;
                        kk1Var.e1.setSpan(no2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) kk1Var.e1).append((CharSequence) zt0.x0(kk1Var.B0 - currentTime));
                    zj1Var.g(spannableStringBuilder, true);
                    u31 u31Var = kk1Var.P0;
                    if (u31Var != null) {
                        y21 y21Var = u31Var.e;
                        if ((y21Var instanceof b31) && y21Var.isAttachedToWindow()) {
                            ep9.q(null, null, 2131752925, new Object[]{zt0.x0(kk1Var.B0 - currentTime)}, ((b31) kk1Var.P0.e).b);
                        }
                    }
                    pl.r(qj1Var2);
                    pl.f3(qj1Var2, 1000L);
                    return;
                }
                zj1Var.g(null, true);
                if (kk1Var.M0) {
                    H = qf6.M0(2131748111, null);
                } else {
                    H = qf6.H(' ', "MonetizationStarsWithdraw", (int) kk1Var.N0);
                }
                zj1Var.i(f5b.Z0(false, H, kk1Var.H0), true, true);
                return;
        }
    }
}
