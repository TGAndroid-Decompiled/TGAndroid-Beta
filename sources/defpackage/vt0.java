package defpackage;

import android.text.SpannableStringBuilder;
public final class vt0 implements Runnable {
    public final byte a;
    public final ju0 b;

    public vt0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                vt0 vt0Var = ju0Var.t0;
                int currentTime = ju0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = ju0Var.b0;
                if (ju0Var.Z <= 0 && ju0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = ju0Var.Q;
                xb xbVar2 = ju0Var.b0;
                if (currentTime < i) {
                    xbVar2.i(kh6.M0(2131752942, null), true, true);
                    if (ju0Var.s0 == null) {
                        ju0Var.s0 = new SpannableStringBuilder("l");
                        wo2 wo2Var = new wo2(2131231985, 0);
                        wo2Var.n = 1;
                        ju0Var.s0.setSpan(wo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ju0Var.s0).append((CharSequence) ju0.x0(ju0Var.Q - currentTime));
                    ju0Var.b0.g(spannableStringBuilder, true);
                    e41 e41Var = ju0Var.k0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            op9.r(null, null, 2131752926, new Object[]{ju0.x0(ju0Var.Q - currentTime)}, ((l31) ju0Var.k0.e).b);
                        }
                    }
                    bm.r(vt0Var);
                    bm.g3(vt0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = ju0Var.b0;
                if (ju0Var.Y) {
                    H = kh6.M0(2131752943, null);
                } else {
                    H = kh6.H(' ', "BotStarsButtonWithdrawShort", (int) ju0Var.Z);
                }
                xbVar3.i(y7b.Z0(false, H, ju0Var.d0), true, true);
                return;
            case 1:
                ju0Var.u0();
                return;
            case 2:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131752930, null));
                return;
            case 3:
                ju0Var.s0();
                return;
            case 4:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131753006, null));
                return;
            case 5:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131753026, null));
                return;
            default:
                ju0Var.c0.setLoading(false);
                return;
        }
    }
}
