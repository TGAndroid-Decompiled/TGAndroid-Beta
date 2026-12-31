package defpackage;

import android.text.SpannableStringBuilder;
public final class tt0 implements Runnable {
    public final byte a;
    public final gu0 b;

    public tt0(gu0 gu0Var, byte b) {
        this.a = b;
        this.b = gu0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        gu0 gu0Var = this.b;
        switch (b) {
            case 0:
                tt0 tt0Var = gu0Var.w0;
                int currentTime = gu0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = gu0Var.e0;
                if (gu0Var.c0 <= 0 && gu0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = gu0Var.T;
                xb xbVar2 = gu0Var.e0;
                if (currentTime < i) {
                    xbVar2.i(rf6.M0(2131752911, null), true, true);
                    if (gu0Var.v0 == null) {
                        gu0Var.v0 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(2131231990, 0);
                        fn2Var.n = 1;
                        gu0Var.v0.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gu0Var.v0).append((CharSequence) gu0.E0(gu0Var.T - currentTime));
                    gu0Var.e0.g(spannableStringBuilder, true);
                    c41 c41Var = gu0Var.n0;
                    if (c41Var != null) {
                        h31 h31Var = c41Var.e;
                        if ((h31Var instanceof j31) && h31Var.isAttachedToWindow()) {
                            dd8.p(null, null, 2131752895, new Object[]{gu0.E0(gu0Var.T - currentTime)}, ((j31) gu0Var.n0.e).b);
                        }
                    }
                    pm.r(tt0Var);
                    pm.i3(tt0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = gu0Var.e0;
                if (gu0Var.b0) {
                    H = rf6.M0(2131752912, null);
                } else {
                    H = rf6.H(' ', "BotStarsButtonWithdrawShort", (int) gu0Var.c0);
                }
                xbVar3.i(n2b.h1(false, H, gu0Var.g0), true, true);
                return;
            case 1:
                gu0Var.B0();
                return;
            case 2:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752899, null));
                return;
            case 3:
                gu0Var.z0();
                return;
            case 4:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752975, null));
                return;
            case 5:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752995, null));
                return;
            default:
                gu0Var.f0.setLoading(false);
                return;
        }
    }
}
