package defpackage;

import android.text.SpannableStringBuilder;
public final class kt0 implements Runnable {
    public final byte a;
    public final yt0 b;

    public kt0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                kt0 kt0Var = yt0Var.t0;
                int currentTime = yt0Var.getConnectionsManager().getCurrentTime();
                ub ubVar = yt0Var.b0;
                if (yt0Var.Z <= 0 && yt0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                ubVar.setEnabled(z);
                int i = yt0Var.Q;
                ub ubVar2 = yt0Var.b0;
                if (currentTime < i) {
                    ubVar2.i(pf6.M0(2131752941, null), true, true);
                    if (yt0Var.s0 == null) {
                        yt0Var.s0 = new SpannableStringBuilder("l");
                        mo2 mo2Var = new mo2(2131231983, 0);
                        mo2Var.n = 1;
                        yt0Var.s0.setSpan(mo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) yt0Var.s0).append((CharSequence) yt0.x0(yt0Var.Q - currentTime));
                    yt0Var.b0.g(spannableStringBuilder, true);
                    t31 t31Var = yt0Var.k0;
                    if (t31Var != null) {
                        x21 x21Var = t31Var.e;
                        if ((x21Var instanceof a31) && x21Var.isAttachedToWindow()) {
                            dn9.r(null, null, 2131752925, new Object[]{yt0.x0(yt0Var.Q - currentTime)}, ((a31) yt0Var.k0.e).b);
                        }
                    }
                    ol.r(kt0Var);
                    ol.e3(kt0Var, 1000L);
                    return;
                }
                ubVar2.g(null, true);
                ub ubVar3 = yt0Var.b0;
                if (yt0Var.Y) {
                    H = pf6.M0(2131752942, null);
                } else {
                    H = pf6.H(' ', "BotStarsButtonWithdrawShort", (int) yt0Var.Z);
                }
                ubVar3.i(f5b.Z0(false, H, yt0Var.d0), true, true);
                return;
            case 1:
                yt0Var.u0();
                return;
            case 2:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131752929, null));
                return;
            case 3:
                yt0Var.s0();
                return;
            case 4:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131753005, null));
                return;
            case 5:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131753025, null));
                return;
            default:
                yt0Var.c0.setLoading(false);
                return;
        }
    }
}
