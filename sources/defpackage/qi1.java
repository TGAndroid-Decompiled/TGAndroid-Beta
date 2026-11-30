package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class qi1 implements Runnable {
    public final byte a;
    public final kj1 b;
    public final int c;

    public qi1(kj1 kj1Var, int i, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                n01.u(kj1Var.getContext(), xd6.M0(i, null));
                return;
            case 1:
                qi1 qi1Var = kj1Var.f1;
                xs0 xs0Var = kj1Var.O0;
                w21.e();
                if (kj1Var.D0.amount < ef7.s1(i).l4.z2.f()) {
                    kj1Var.M0 = true;
                    f = kj1Var.D0.amount;
                    kj1Var.N0 = f;
                } else {
                    kj1Var.M0 = false;
                    f = ef7.s1(i).l4.z2.f();
                    kj1Var.N0 = f;
                }
                kj1Var.L0 = true;
                xs0Var.setText(Long.toString(f));
                xs0Var.setSelection(xs0Var.getText().length());
                kj1Var.L0 = false;
                hl.r(qi1Var);
                qi1Var.run();
                return;
            default:
                qi1 qi1Var2 = kj1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                zi1 zi1Var = kj1Var.G0;
                if (kj1Var.N0 <= 0 && kj1Var.B0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                zi1Var.setEnabled(z);
                if (currentTime < kj1Var.B0) {
                    zi1Var.i(xd6.M0(2131748113, null), true, true);
                    if (kj1Var.e1 == null) {
                        kj1Var.e1 = new SpannableStringBuilder("l");
                        gn2 gn2Var = new gn2(2131231983, 0);
                        gn2Var.n = 1;
                        kj1Var.e1.setSpan(gn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) kj1Var.e1).append((CharSequence) at0.w0(kj1Var.B0 - currentTime));
                    zi1Var.g(spannableStringBuilder, true);
                    w21 w21Var = kj1Var.P0;
                    if (w21Var != null) {
                        a21 a21Var = w21Var.e;
                        if ((a21Var instanceof d21) && a21Var.isAttachedToWindow()) {
                            jl9.q(null, null, 2131752925, new Object[]{at0.w0(kj1Var.B0 - currentTime)}, ((d21) kj1Var.P0.e).b);
                        }
                    }
                    hl.r(qi1Var2);
                    hl.e3(qi1Var2, 1000L);
                    return;
                }
                zi1Var.g(null, true);
                if (kj1Var.M0) {
                    H = xd6.M0(2131748114, null);
                } else {
                    H = xd6.H(' ', "MonetizationStarsWithdraw", (int) kj1Var.N0);
                }
                zi1Var.i(h3b.Y0(false, H, kj1Var.H0), true, true);
                return;
        }
    }
}
