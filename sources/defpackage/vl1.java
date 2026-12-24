package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class vl1 implements Runnable {
    public final byte a;
    public final pm1 b;
    public final int c;

    public vl1(pm1 pm1Var, int i, byte b) {
        this.a = b;
        this.b = pm1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                m31.u(pm1Var.getContext(), xo6.M0(i, null));
                return;
            case 1:
                vl1 vl1Var = pm1Var.i1;
                ad adVar = pm1Var.R0;
                w51.e();
                if (pm1Var.G0.amount < pq7.v1(i).r4.F2.f()) {
                    pm1Var.P0 = true;
                    f = pm1Var.G0.amount;
                    pm1Var.Q0 = f;
                } else {
                    pm1Var.P0 = false;
                    f = pq7.v1(i).r4.F2.f();
                    pm1Var.Q0 = f;
                }
                pm1Var.O0 = true;
                adVar.setText(Long.toString(f));
                adVar.setSelection(adVar.getText().length());
                pm1Var.O0 = false;
                cn.r(vl1Var);
                vl1Var.run();
                return;
            default:
                vl1 vl1Var2 = pm1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                em1 em1Var = pm1Var.J0;
                if (pm1Var.Q0 <= 0 && pm1Var.E0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                em1Var.setEnabled(z);
                if (currentTime < pm1Var.E0) {
                    em1Var.i(xo6.M0(2131747998, null), true, true);
                    if (pm1Var.h1 == null) {
                        pm1Var.h1 = new SpannableStringBuilder("l");
                        pr2 pr2Var = new pr2(2131231990, 0);
                        pr2Var.n = 1;
                        pm1Var.h1.setSpan(pr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pm1Var.h1).append((CharSequence) wv0.F0(pm1Var.E0 - currentTime));
                    em1Var.g(spannableStringBuilder, true);
                    w51 w51Var = pm1Var.S0;
                    if (w51Var != null) {
                        a51 a51Var = w51Var.e;
                        if ((a51Var instanceof d51) && a51Var.isAttachedToWindow()) {
                            dg9.r(null, null, 2131752895, new Object[]{wv0.F0(pm1Var.E0 - currentTime)}, ((d51) pm1Var.S0.e).b);
                        }
                    }
                    cn.r(vl1Var2);
                    cn.h3(vl1Var2, 1000L);
                    return;
                }
                em1Var.g(null, true);
                if (pm1Var.P0) {
                    H = xo6.M0(2131747999, null);
                } else {
                    H = xo6.H(' ', "MonetizationStarsWithdraw", (int) pm1Var.Q0);
                }
                em1Var.i(djb.h1(false, H, pm1Var.K0), true, true);
                return;
        }
    }
}
