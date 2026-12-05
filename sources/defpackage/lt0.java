package defpackage;

import android.text.SpannableStringBuilder;
public final class lt0 implements Runnable {
    public final byte a;
    public final zt0 b;

    public lt0(zt0 zt0Var, byte b) {
        this.a = b;
        this.b = zt0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        zt0 zt0Var = this.b;
        switch (b) {
            case 0:
                lt0 lt0Var = zt0Var.t0;
                int currentTime = zt0Var.getConnectionsManager().getCurrentTime();
                ub ubVar = zt0Var.b0;
                if (zt0Var.Z <= 0 && zt0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                ubVar.setEnabled(z);
                int i = zt0Var.Q;
                ub ubVar2 = zt0Var.b0;
                if (currentTime < i) {
                    ubVar2.i(ag6.M0(2131752941, null), true, true);
                    if (zt0Var.s0 == null) {
                        zt0Var.s0 = new SpannableStringBuilder("l");
                        no2 no2Var = new no2(2131231983, 0);
                        no2Var.n = 1;
                        zt0Var.s0.setSpan(no2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) zt0Var.s0).append((CharSequence) zt0.x0(zt0Var.Q - currentTime));
                    zt0Var.b0.g(spannableStringBuilder, true);
                    u31 u31Var = zt0Var.k0;
                    if (u31Var != null) {
                        y21 y21Var = u31Var.e;
                        if ((y21Var instanceof b31) && y21Var.isAttachedToWindow()) {
                            io9.q(null, null, 2131752925, new Object[]{zt0.x0(zt0Var.Q - currentTime)}, ((b31) zt0Var.k0.e).b);
                        }
                    }
                    pl.r(lt0Var);
                    pl.f3(lt0Var, 1000L);
                    return;
                }
                ubVar2.g(null, true);
                ub ubVar3 = zt0Var.b0;
                if (zt0Var.Y) {
                    H = ag6.M0(2131752942, null);
                } else {
                    H = ag6.H(' ', "BotStarsButtonWithdrawShort", (int) zt0Var.Z);
                }
                ubVar3.i(t6b.Z0(false, H, zt0Var.d0), true, true);
                return;
            case 1:
                zt0Var.u0();
                return;
            case 2:
                l11.u(zt0Var.getParentActivity(), ag6.M0(2131752929, null));
                return;
            case 3:
                zt0Var.s0();
                return;
            case 4:
                l11.u(zt0Var.getParentActivity(), ag6.M0(2131753005, null));
                return;
            case 5:
                l11.u(zt0Var.getParentActivity(), ag6.M0(2131753025, null));
                return;
            default:
                zt0Var.c0.setLoading(false);
                return;
        }
    }
}
