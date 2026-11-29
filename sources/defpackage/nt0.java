package defpackage;

import android.text.SpannableStringBuilder;
public final class nt0 implements Runnable {
    public final byte a;
    public final au0 b;

    public nt0(au0 au0Var, byte b) {
        this.a = b;
        this.b = au0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        au0 au0Var = this.b;
        switch (b) {
            case 0:
                nt0 nt0Var = au0Var.t0;
                int currentTime = au0Var.getConnectionsManager().getCurrentTime();
                ub ubVar = au0Var.b0;
                if (au0Var.Z <= 0 && au0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                ubVar.setEnabled(z);
                int i = au0Var.Q;
                ub ubVar2 = au0Var.b0;
                if (currentTime < i) {
                    ubVar2.i(nd6.M0(2131752917, null), true, true);
                    if (au0Var.s0 == null) {
                        au0Var.s0 = new SpannableStringBuilder("l");
                        do2 do2Var = new do2(2131231981, 0);
                        do2Var.n = 1;
                        au0Var.s0.setSpan(do2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) au0Var.s0).append((CharSequence) au0.x0(au0Var.Q - currentTime));
                    au0Var.b0.g(spannableStringBuilder, true);
                    v31 v31Var = au0Var.k0;
                    if (v31Var != null) {
                        z21 z21Var = v31Var.e;
                        if ((z21Var instanceof c31) && z21Var.isAttachedToWindow()) {
                            mk9.r(null, null, 2131752901, new Object[]{au0.x0(au0Var.Q - currentTime)}, ((c31) au0Var.k0.e).b);
                        }
                    }
                    hm.r(nt0Var);
                    hm.d3(nt0Var, 1000L);
                    return;
                }
                ubVar2.g(null, true);
                ub ubVar3 = au0Var.b0;
                if (au0Var.Y) {
                    H = nd6.M0(2131752918, null);
                } else {
                    H = nd6.H(' ', "BotStarsButtonWithdrawShort", (int) au0Var.Z);
                }
                ubVar3.i(h2b.Z0(false, H, au0Var.d0), true, true);
                return;
            case 1:
                au0Var.u0();
                return;
            case 2:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131752905, null));
                return;
            case 3:
                au0Var.s0();
                return;
            case 4:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131752981, null));
                return;
            case 5:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131753001, null));
                return;
            default:
                au0Var.c0.setLoading(false);
                return;
        }
    }
}
