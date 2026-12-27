package defpackage;

import android.text.SpannableStringBuilder;
public final class ev0 implements Runnable {
    public final byte a;
    public final rv0 b;

    public ev0(rv0 rv0Var, byte b) {
        this.a = b;
        this.b = rv0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        rv0 rv0Var = this.b;
        switch (b) {
            case 0:
                ev0 ev0Var = rv0Var.w0;
                int currentTime = rv0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = rv0Var.e0;
                if (rv0Var.c0 <= 0 && rv0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = rv0Var.T;
                xb xbVar2 = rv0Var.e0;
                if (currentTime < i) {
                    xbVar2.i(qo6.M0(2131752911, null), true, true);
                    if (rv0Var.v0 == null) {
                        rv0Var.v0 = new SpannableStringBuilder("l");
                        hr2 hr2Var = new hr2(2131231990, 0);
                        hr2Var.n = 1;
                        rv0Var.v0.setSpan(hr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rv0Var.v0).append((CharSequence) rv0.F0(rv0Var.T - currentTime));
                    rv0Var.e0.g(spannableStringBuilder, true);
                    q51 q51Var = rv0Var.n0;
                    if (q51Var != null) {
                        u41 u41Var = q51Var.e;
                        if ((u41Var instanceof x41) && u41Var.isAttachedToWindow()) {
                            de9.q(null, null, 2131752895, new Object[]{rv0.F0(rv0Var.T - currentTime)}, ((x41) rv0Var.n0.e).b);
                        }
                    }
                    an.r(ev0Var);
                    an.i3(ev0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = rv0Var.e0;
                if (rv0Var.b0) {
                    H = qo6.M0(2131752912, null);
                } else {
                    H = qo6.H(' ', "BotStarsButtonWithdrawShort", (int) rv0Var.c0);
                }
                xbVar3.i(wib.h1(false, H, rv0Var.g0), true, true);
                return;
            case 1:
                rv0Var.C0();
                return;
            case 2:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752899, null));
                return;
            case 3:
                rv0Var.A0();
                return;
            case 4:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752975, null));
                return;
            case 5:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752995, null));
                return;
            default:
                rv0Var.f0.setLoading(false);
                return;
        }
    }
}
