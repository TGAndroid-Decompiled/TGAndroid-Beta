package defpackage;

import android.text.SpannableStringBuilder;
public final class eu0 implements Runnable {
    public final byte a;
    public final ru0 b;

    public eu0(ru0 ru0Var, byte b) {
        this.a = b;
        this.b = ru0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        ru0 ru0Var = this.b;
        switch (b) {
            case 0:
                eu0 eu0Var = ru0Var.w0;
                int currentTime = ru0Var.getConnectionsManager().getCurrentTime();
                vb vbVar = ru0Var.e0;
                if (ru0Var.c0 <= 0 && ru0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                vbVar.setEnabled(z);
                int i = ru0Var.T;
                vb vbVar2 = ru0Var.e0;
                if (currentTime < i) {
                    vbVar2.i(fj6.M0(2131752911, null), true, true);
                    if (ru0Var.v0 == null) {
                        ru0Var.v0 = new SpannableStringBuilder("l");
                        to2 to2Var = new to2(2131231990, 0);
                        to2Var.n = 1;
                        ru0Var.v0.setSpan(to2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ru0Var.v0).append((CharSequence) ru0.F0(ru0Var.T - currentTime));
                    ru0Var.e0.g(spannableStringBuilder, true);
                    o41 o41Var = ru0Var.n0;
                    if (o41Var != null) {
                        t31 t31Var = o41Var.e;
                        if ((t31Var instanceof v31) && t31Var.isAttachedToWindow()) {
                            y69.q(null, null, 2131752895, new Object[]{ru0.F0(ru0Var.T - currentTime)}, ((v31) ru0Var.n0.e).b);
                        }
                    }
                    nm.r(eu0Var);
                    nm.i3(eu0Var, 1000L);
                    return;
                }
                vbVar2.g(null, true);
                vb vbVar3 = ru0Var.e0;
                if (ru0Var.b0) {
                    H = fj6.M0(2131752912, null);
                } else {
                    H = fj6.H(' ', "BotStarsButtonWithdrawShort", (int) ru0Var.c0);
                }
                vbVar3.i(l9b.h1(false, H, ru0Var.g0), true, true);
                return;
            case 1:
                ru0Var.C0();
                return;
            case 2:
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752899, null));
                return;
            case 3:
                ru0Var.A0();
                return;
            case 4:
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752975, null));
                return;
            case 5:
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752995, null));
                return;
            default:
                ru0Var.f0.setLoading(false);
                return;
        }
    }
}
