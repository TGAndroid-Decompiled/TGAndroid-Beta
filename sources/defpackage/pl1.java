package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class pl1 implements Runnable {
    public final byte a;
    public final jm1 b;
    public final int c;

    public pl1(jm1 jm1Var, int i, byte b) {
        this.a = b;
        this.b = jm1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                g31.u(jm1Var.getContext(), qo6.M0(i, null));
                return;
            case 1:
                pl1 pl1Var = jm1Var.i1;
                ad adVar = jm1Var.R0;
                q51.e();
                if (jm1Var.G0.amount < kq7.w1(i).r4.H2.f()) {
                    jm1Var.P0 = true;
                    f = jm1Var.G0.amount;
                    jm1Var.Q0 = f;
                } else {
                    jm1Var.P0 = false;
                    f = kq7.w1(i).r4.H2.f();
                    jm1Var.Q0 = f;
                }
                jm1Var.O0 = true;
                adVar.setText(Long.toString(f));
                adVar.setSelection(adVar.getText().length());
                jm1Var.O0 = false;
                an.r(pl1Var);
                pl1Var.run();
                return;
            default:
                pl1 pl1Var2 = jm1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                yl1 yl1Var = jm1Var.J0;
                if (jm1Var.Q0 <= 0 && jm1Var.E0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                yl1Var.setEnabled(z);
                if (currentTime < jm1Var.E0) {
                    yl1Var.i(qo6.M0(2131748001, null), true, true);
                    if (jm1Var.h1 == null) {
                        jm1Var.h1 = new SpannableStringBuilder("l");
                        hr2 hr2Var = new hr2(2131231990, 0);
                        hr2Var.n = 1;
                        jm1Var.h1.setSpan(hr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jm1Var.h1).append((CharSequence) rv0.F0(jm1Var.E0 - currentTime));
                    yl1Var.g(spannableStringBuilder, true);
                    q51 q51Var = jm1Var.S0;
                    if (q51Var != null) {
                        u41 u41Var = q51Var.e;
                        if ((u41Var instanceof x41) && u41Var.isAttachedToWindow()) {
                            de9.q(null, null, 2131752895, new Object[]{rv0.F0(jm1Var.E0 - currentTime)}, ((x41) jm1Var.S0.e).b);
                        }
                    }
                    an.r(pl1Var2);
                    an.i3(pl1Var2, 1000L);
                    return;
                }
                yl1Var.g(null, true);
                if (jm1Var.P0) {
                    H = qo6.M0(2131748002, null);
                } else {
                    H = qo6.H(' ', "MonetizationStarsWithdraw", (int) jm1Var.Q0);
                }
                yl1Var.i(wib.h1(false, H, jm1Var.K0), true, true);
                return;
        }
    }
}
