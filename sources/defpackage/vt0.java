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
                wb wbVar = ju0Var.b0;
                if (ju0Var.Z <= 0 && ju0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                wbVar.setEnabled(z);
                int i = ju0Var.Q;
                wb wbVar2 = ju0Var.b0;
                if (currentTime < i) {
                    wbVar2.i(jh6.M0(2131752943, null), true, true);
                    if (ju0Var.s0 == null) {
                        ju0Var.s0 = new SpannableStringBuilder("l");
                        wo2 wo2Var = new wo2(2131231985, 0);
                        wo2Var.n = 1;
                        ju0Var.s0.setSpan(wo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ju0Var.s0).append((CharSequence) ju0.y0(ju0Var.Q - currentTime));
                    ju0Var.b0.g(spannableStringBuilder, true);
                    e41 e41Var = ju0Var.k0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            gp9.r(null, null, 2131752927, new Object[]{ju0.y0(ju0Var.Q - currentTime)}, ((l31) ju0Var.k0.e).b);
                        }
                    }
                    am.r(vt0Var);
                    am.g3(vt0Var, 1000L);
                    return;
                }
                wbVar2.g(null, true);
                wb wbVar3 = ju0Var.b0;
                if (ju0Var.Y) {
                    H = jh6.M0(2131752944, null);
                } else {
                    H = jh6.H(' ', "BotStarsButtonWithdrawShort", (int) ju0Var.Z);
                }
                wbVar3.i(t7b.a1(false, H, ju0Var.d0), true, true);
                return;
            case 1:
                ju0Var.v0();
                return;
            case 2:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131752931, null));
                return;
            case 3:
                ju0Var.t0();
                return;
            case 4:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131753007, null));
                return;
            case 5:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131753027, null));
                return;
            default:
                ju0Var.c0.setLoading(false);
                return;
        }
    }
}
