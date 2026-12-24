package defpackage;

import android.text.SpannableStringBuilder;
public final class jv0 implements Runnable {
    public final byte a;
    public final wv0 b;

    public jv0(wv0 wv0Var, byte b) {
        this.a = b;
        this.b = wv0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        wv0 wv0Var = this.b;
        switch (b) {
            case 0:
                jv0 jv0Var = wv0Var.w0;
                int currentTime = wv0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = wv0Var.e0;
                if (wv0Var.c0 <= 0 && wv0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = wv0Var.T;
                xb xbVar2 = wv0Var.e0;
                if (currentTime < i) {
                    xbVar2.i(xo6.M0(2131752911, null), true, true);
                    if (wv0Var.v0 == null) {
                        wv0Var.v0 = new SpannableStringBuilder("l");
                        pr2 pr2Var = new pr2(2131231990, 0);
                        pr2Var.n = 1;
                        wv0Var.v0.setSpan(pr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) wv0Var.v0).append((CharSequence) wv0.F0(wv0Var.T - currentTime));
                    wv0Var.e0.g(spannableStringBuilder, true);
                    w51 w51Var = wv0Var.n0;
                    if (w51Var != null) {
                        a51 a51Var = w51Var.e;
                        if ((a51Var instanceof d51) && a51Var.isAttachedToWindow()) {
                            dg9.r(null, null, 2131752895, new Object[]{wv0.F0(wv0Var.T - currentTime)}, ((d51) wv0Var.n0.e).b);
                        }
                    }
                    cn.r(jv0Var);
                    cn.h3(jv0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = wv0Var.e0;
                if (wv0Var.b0) {
                    H = xo6.M0(2131752912, null);
                } else {
                    H = xo6.H(' ', "BotStarsButtonWithdrawShort", (int) wv0Var.c0);
                }
                xbVar3.i(djb.h1(false, H, wv0Var.g0), true, true);
                return;
            case 1:
                wv0Var.C0();
                return;
            case 2:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752899, null));
                return;
            case 3:
                wv0Var.A0();
                return;
            case 4:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752975, null));
                return;
            case 5:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752995, null));
                return;
            default:
                wv0Var.f0.setLoading(false);
                return;
        }
    }
}
