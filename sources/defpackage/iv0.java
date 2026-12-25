package defpackage;

import android.text.SpannableStringBuilder;
public final class iv0 implements Runnable {
    public final byte a;
    public final vv0 b;

    public iv0(vv0 vv0Var, byte b) {
        this.a = b;
        this.b = vv0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        vv0 vv0Var = this.b;
        switch (b) {
            case 0:
                iv0 iv0Var = vv0Var.w0;
                int currentTime = vv0Var.getConnectionsManager().getCurrentTime();
                xb xbVar = vv0Var.e0;
                if (vv0Var.c0 <= 0 && vv0Var.T <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                xbVar.setEnabled(z);
                int i = vv0Var.T;
                xb xbVar2 = vv0Var.e0;
                if (currentTime < i) {
                    xbVar2.i(uo6.M0(2131752911, null), true, true);
                    if (vv0Var.v0 == null) {
                        vv0Var.v0 = new SpannableStringBuilder("l");
                        nr2 nr2Var = new nr2(2131231990, 0);
                        nr2Var.n = 1;
                        vv0Var.v0.setSpan(nr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) vv0Var.v0).append((CharSequence) vv0.F0(vv0Var.T - currentTime));
                    vv0Var.e0.g(spannableStringBuilder, true);
                    u51 u51Var = vv0Var.n0;
                    if (u51Var != null) {
                        y41 y41Var = u51Var.e;
                        if ((y41Var instanceof b51) && y41Var.isAttachedToWindow()) {
                            hd9.q(null, null, 2131752895, new Object[]{vv0.F0(vv0Var.T - currentTime)}, ((b51) vv0Var.n0.e).b);
                        }
                    }
                    cn.r(iv0Var);
                    cn.h3(iv0Var, 1000L);
                    return;
                }
                xbVar2.g(null, true);
                xb xbVar3 = vv0Var.e0;
                if (vv0Var.b0) {
                    H = uo6.M0(2131752912, null);
                } else {
                    H = uo6.H(' ', "BotStarsButtonWithdrawShort", (int) vv0Var.c0);
                }
                xbVar3.i(eib.h1(false, H, vv0Var.g0), true, true);
                return;
            case 1:
                vv0Var.C0();
                return;
            case 2:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752899, null));
                return;
            case 3:
                vv0Var.A0();
                return;
            case 4:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752975, null));
                return;
            case 5:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752995, null));
                return;
            default:
                vv0Var.f0.setLoading(false);
                return;
        }
    }
}
