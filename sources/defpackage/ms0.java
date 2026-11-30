package defpackage;

import android.text.SpannableStringBuilder;
public final class ms0 implements Runnable {
    public final byte a;
    public final at0 b;

    public ms0(at0 at0Var, byte b) {
        this.a = b;
        this.b = at0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        at0 at0Var = this.b;
        switch (b) {
            case 0:
                ms0 ms0Var = at0Var.t0;
                int currentTime = at0Var.getConnectionsManager().getCurrentTime();
                tb tbVar = at0Var.b0;
                if (at0Var.Z <= 0 && at0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                tbVar.setEnabled(z);
                int i = at0Var.Q;
                tb tbVar2 = at0Var.b0;
                if (currentTime < i) {
                    tbVar2.i(sc6.M0(2131752941, null), true, true);
                    if (at0Var.s0 == null) {
                        at0Var.s0 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(2131231983, 0);
                        fn2Var.n = 1;
                        at0Var.s0.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) at0Var.s0).append((CharSequence) at0.w0(at0Var.Q - currentTime));
                    at0Var.b0.g(spannableStringBuilder, true);
                    w21 w21Var = at0Var.k0;
                    if (w21Var != null) {
                        a21 a21Var = w21Var.e;
                        if ((a21Var instanceof d21) && a21Var.isAttachedToWindow()) {
                            ck9.r(null, null, 2131752925, new Object[]{at0.w0(at0Var.Q - currentTime)}, ((d21) at0Var.k0.e).b);
                        }
                    }
                    gl.r(ms0Var);
                    gl.e3(ms0Var, 1000L);
                    return;
                }
                tbVar2.g(null, true);
                tb tbVar3 = at0Var.b0;
                if (at0Var.Y) {
                    H = sc6.M0(2131752942, null);
                } else {
                    H = sc6.H(' ', "BotStarsButtonWithdrawShort", (int) at0Var.Z);
                }
                tbVar3.i(b2b.Y0(false, H, at0Var.d0), true, true);
                return;
            case 1:
                at0Var.s0();
                return;
            case 2:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131752929, null));
                return;
            case 3:
                at0Var.q0();
                return;
            case 4:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131753005, null));
                return;
            case 5:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131753025, null));
                return;
            default:
                at0Var.c0.setLoading(false);
                return;
        }
    }
}
