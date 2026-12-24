package defpackage;

import android.text.SpannableStringBuilder;
public final class rt0 implements Runnable {
    public final byte a;
    public final fu0 b;

    public rt0(fu0 fu0Var, byte b) {
        this.a = b;
        this.b = fu0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        fu0 fu0Var = this.b;
        switch (b) {
            case 0:
                rt0 rt0Var = fu0Var.t0;
                int currentTime = fu0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = fu0Var.b0;
                if (fu0Var.Z <= 0 && fu0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = fu0Var.Q;
                xb xbVar2 = fu0Var.b0;
                if (currentTime < i) {
                    xbVar2.i(wi6.M0(2131752943, null), true, true);
                    if (fu0Var.s0 == null) {
                        fu0Var.s0 = new SpannableStringBuilder("l");
                        gp2 gp2Var = new gp2(2131231989, 0);
                        gp2Var.n = 1;
                        fu0Var.s0.setSpan(gp2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fu0Var.s0).append((CharSequence) fu0.y0(fu0Var.Q - currentTime));
                    fu0Var.b0.g(spannableStringBuilder, true);
                    b41 b41Var = fu0Var.k0;
                    if (b41Var != null) {
                        f31 f31Var = b41Var.e;
                        if ((f31Var instanceof i31) && f31Var.isAttachedToWindow()) {
                            nu9.r(null, null, 2131752927, new Object[]{fu0.y0(fu0Var.Q - currentTime)}, ((i31) fu0Var.k0.e).b);
                        }
                    }
                    bm.r(rt0Var);
                    bm.h3(rt0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = fu0Var.b0;
                if (fu0Var.Y) {
                    H = wi6.M0(2131752944, null);
                } else {
                    H = wi6.H(' ', "BotStarsButtonWithdrawShort", (int) fu0Var.Z);
                }
                xbVar3.i(fbb.a1(false, H, fu0Var.d0), true, true);
                return;
            case 1:
                fu0Var.v0();
                return;
            case 2:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131752931, null));
                return;
            case 3:
                fu0Var.t0();
                return;
            case 4:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131753007, null));
                return;
            case 5:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131753027, null));
                return;
            default:
                fu0Var.c0.setLoading(false);
                return;
        }
    }
}
