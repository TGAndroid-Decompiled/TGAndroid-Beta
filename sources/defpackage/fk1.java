package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class fk1 implements Runnable {
    public final byte a;
    public final zk1 b;
    public final int c;

    public fk1(zk1 zk1Var, int i, byte b) {
        this.a = b;
        this.b = zk1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                f21.u(zk1Var.getContext(), fj6.M0(i, null));
                return;
            case 1:
                fk1 fk1Var = zk1Var.i1;
                wc wcVar = zk1Var.R0;
                o41.e();
                if (zk1Var.G0.amount < mk7.w1(i).r4.I2.f()) {
                    zk1Var.P0 = true;
                    f = zk1Var.G0.amount;
                    zk1Var.Q0 = f;
                } else {
                    zk1Var.P0 = false;
                    f = mk7.w1(i).r4.I2.f();
                    zk1Var.Q0 = f;
                }
                zk1Var.O0 = true;
                wcVar.setText(Long.toString(f));
                wcVar.setSelection(wcVar.getText().length());
                zk1Var.O0 = false;
                nm.r(fk1Var);
                fk1Var.run();
                return;
            default:
                fk1 fk1Var2 = zk1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                ok1 ok1Var = zk1Var.J0;
                if (zk1Var.Q0 <= 0 && zk1Var.E0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                ok1Var.setEnabled(z);
                if (currentTime < zk1Var.E0) {
                    ok1Var.i(fj6.M0(2131747968, null), true, true);
                    if (zk1Var.h1 == null) {
                        zk1Var.h1 = new SpannableStringBuilder("l");
                        to2 to2Var = new to2(2131231990, 0);
                        to2Var.n = 1;
                        zk1Var.h1.setSpan(to2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) zk1Var.h1).append((CharSequence) ru0.F0(zk1Var.E0 - currentTime));
                    ok1Var.g(spannableStringBuilder, true);
                    o41 o41Var = zk1Var.S0;
                    if (o41Var != null) {
                        t31 t31Var = o41Var.e;
                        if ((t31Var instanceof v31) && t31Var.isAttachedToWindow()) {
                            y69.q(null, null, 2131752895, new Object[]{ru0.F0(zk1Var.E0 - currentTime)}, ((v31) zk1Var.S0.e).b);
                        }
                    }
                    nm.r(fk1Var2);
                    nm.i3(fk1Var2, 1000L);
                    return;
                }
                ok1Var.g(null, true);
                if (zk1Var.P0) {
                    H = fj6.M0(2131747969, null);
                } else {
                    H = fj6.H(' ', "MonetizationStarsWithdraw", (int) zk1Var.Q0);
                }
                ok1Var.i(l9b.h1(false, H, zk1Var.K0), true, true);
                return;
        }
    }
}
