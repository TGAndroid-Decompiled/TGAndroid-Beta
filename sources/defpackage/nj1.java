package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class nj1 implements Runnable {
    public final byte a;
    public final gk1 b;
    public final int c;

    public nj1(gk1 gk1Var, int i, byte b) {
        this.a = b;
        this.b = gk1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                j4h.u(gk1Var.getContext(), rf6.M0(i, null));
                return;
            case 1:
                nj1 nj1Var = gk1Var.i1;
                yc ycVar = gk1Var.R0;
                c41.e();
                if (gk1Var.G0.amount < gg7.w1(i).r4.I2.f()) {
                    gk1Var.P0 = true;
                    f = gk1Var.G0.amount;
                    gk1Var.Q0 = f;
                } else {
                    gk1Var.P0 = false;
                    f = gg7.w1(i).r4.I2.f();
                    gk1Var.Q0 = f;
                }
                gk1Var.O0 = true;
                ycVar.setText(Long.toString(f));
                ycVar.setSelection(ycVar.getText().length());
                gk1Var.O0 = false;
                pm.r(nj1Var);
                nj1Var.run();
                return;
            default:
                nj1 nj1Var2 = gk1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                wj1 wj1Var = gk1Var.J0;
                if (gk1Var.Q0 <= 0 && gk1Var.E0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                wj1Var.setEnabled(z);
                if (currentTime < gk1Var.E0) {
                    wj1Var.i(rf6.M0(2131747968, null), true, true);
                    if (gk1Var.h1 == null) {
                        gk1Var.h1 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(2131231990, 0);
                        fn2Var.n = 1;
                        gk1Var.h1.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gk1Var.h1).append((CharSequence) gu0.E0(gk1Var.E0 - currentTime));
                    wj1Var.g(spannableStringBuilder, true);
                    c41 c41Var = gk1Var.S0;
                    if (c41Var != null) {
                        h31 h31Var = c41Var.e;
                        if ((h31Var instanceof j31) && h31Var.isAttachedToWindow()) {
                            dd8.p(null, null, 2131752895, new Object[]{gu0.E0(gk1Var.E0 - currentTime)}, ((j31) gk1Var.S0.e).b);
                        }
                    }
                    pm.r(nj1Var2);
                    pm.i3(nj1Var2, 1000L);
                    return;
                }
                wj1Var.g(null, true);
                if (gk1Var.P0) {
                    H = rf6.M0(2131747969, null);
                } else {
                    H = rf6.H(' ', "MonetizationStarsWithdraw", (int) gk1Var.Q0);
                }
                wj1Var.i(n2b.h1(false, H, gk1Var.K0), true, true);
                return;
        }
    }
}
