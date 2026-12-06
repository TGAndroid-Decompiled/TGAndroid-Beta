package defpackage;

import android.text.SpannableStringBuilder;
public final class qt0 implements Runnable {
    public final byte a;
    public final eu0 b;

    public qt0(eu0 eu0Var, byte b) {
        this.a = b;
        this.b = eu0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        eu0 eu0Var = this.b;
        switch (b) {
            case 0:
                qt0 qt0Var = eu0Var.t0;
                int currentTime = eu0Var.getConnectionsManager().getCurrentTime();
                wb wbVar = eu0Var.b0;
                if (eu0Var.Z <= 0 && eu0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                wbVar.setEnabled(z);
                int i = eu0Var.Q;
                wb wbVar2 = eu0Var.b0;
                if (currentTime < i) {
                    wbVar2.i(fg6.M0(2131752942, null), true, true);
                    if (eu0Var.s0 == null) {
                        eu0Var.s0 = new SpannableStringBuilder("l");
                        ro2 ro2Var = new ro2(2131231983, 0);
                        ro2Var.n = 1;
                        eu0Var.s0.setSpan(ro2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) eu0Var.s0).append((CharSequence) eu0.x0(eu0Var.Q - currentTime));
                    eu0Var.b0.g(spannableStringBuilder, true);
                    z31 z31Var = eu0Var.k0;
                    if (z31Var != null) {
                        d31 d31Var = z31Var.e;
                        if ((d31Var instanceof g31) && d31Var.isAttachedToWindow()) {
                            to9.r(null, null, 2131752926, new Object[]{eu0.x0(eu0Var.Q - currentTime)}, ((g31) eu0Var.k0.e).b);
                        }
                    }
                    ul.r(qt0Var);
                    ul.f3(qt0Var, 1000L);
                    return;
                }
                wbVar2.g(null, true);
                wb wbVar3 = eu0Var.b0;
                if (eu0Var.Y) {
                    H = fg6.M0(2131752943, null);
                } else {
                    H = fg6.H(' ', "BotStarsButtonWithdrawShort", (int) eu0Var.Z);
                }
                wbVar3.i(c7b.Z0(false, H, eu0Var.d0), true, true);
                return;
            case 1:
                eu0Var.u0();
                return;
            case 2:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131752930, null));
                return;
            case 3:
                eu0Var.s0();
                return;
            case 4:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131753006, null));
                return;
            case 5:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131753026, null));
                return;
            default:
                eu0Var.c0.setLoading(false);
                return;
        }
    }
}
