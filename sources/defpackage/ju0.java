package defpackage;

import android.text.SpannableStringBuilder;
public final class ju0 implements Runnable {
    public final byte a;
    public final xu0 b;

    public ju0(xu0 xu0Var, byte b) {
        this.a = b;
        this.b = xu0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        xu0 xu0Var = this.b;
        switch (b) {
            case 0:
                ju0 ju0Var = xu0Var.w0;
                int currentTime = xu0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = xu0Var.e0;
                if (xu0Var.c0 <= 0 && xu0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = xu0Var.T;
                xb xbVar2 = xu0Var.e0;
                if (currentTime < i) {
                    xbVar2.i(on6.M0(2131752943, null), true, true);
                    if (xu0Var.v0 == null) {
                        xu0Var.v0 = new SpannableStringBuilder("l");
                        mq2 mq2Var = new mq2(2131231989, 0);
                        mq2Var.n = 1;
                        xu0Var.v0.setSpan(mq2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xu0Var.v0).append((CharSequence) xu0.F0(xu0Var.T - currentTime));
                    xu0Var.e0.g(spannableStringBuilder, true);
                    w41 w41Var = xu0Var.n0;
                    if (w41Var != null) {
                        a41 a41Var = w41Var.e;
                        if ((a41Var instanceof d41) && a41Var.isAttachedToWindow()) {
                            le9.r(null, null, 2131752927, new Object[]{xu0.F0(xu0Var.T - currentTime)}, ((d41) xu0Var.n0.e).b);
                        }
                    }
                    cm.r(ju0Var);
                    cm.g3(ju0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = xu0Var.e0;
                if (xu0Var.b0) {
                    H = on6.M0(2131752944, null);
                } else {
                    H = on6.H(' ', "BotStarsButtonWithdrawShort", (int) xu0Var.c0);
                }
                xbVar3.i(fhb.h1(false, H, xu0Var.g0), true, true);
                return;
            case 1:
                xu0Var.C0();
                return;
            case 2:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131752931, null));
                return;
            case 3:
                xu0Var.A0();
                return;
            case 4:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131753007, null));
                return;
            case 5:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131753027, null));
                return;
            default:
                xu0Var.f0.setLoading(false);
                return;
        }
    }
}
