package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class cj1 implements Runnable {
    public final byte a;
    public final wj1 b;
    public final int c;

    public cj1(wj1 wj1Var, int i, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                y01.u(wj1Var.getContext(), ue6.M0(i, null));
                return;
            case 1:
                cj1 cj1Var = wj1Var.f1;
                jt0 jt0Var = wj1Var.O0;
                h31.e();
                if (wj1Var.D0.amount < fg7.s1(i).l4.z2.f()) {
                    wj1Var.M0 = true;
                    f = wj1Var.D0.amount;
                    wj1Var.N0 = f;
                } else {
                    wj1Var.M0 = false;
                    f = fg7.s1(i).l4.z2.f();
                    wj1Var.N0 = f;
                }
                wj1Var.L0 = true;
                jt0Var.setText(Long.toString(f));
                jt0Var.setSelection(jt0Var.getText().length());
                wj1Var.L0 = false;
                gl.r(cj1Var);
                cj1Var.run();
                return;
            default:
                cj1 cj1Var2 = wj1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                lj1 lj1Var = wj1Var.G0;
                if (wj1Var.N0 <= 0 && wj1Var.B0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                lj1Var.setEnabled(z);
                if (currentTime < wj1Var.B0) {
                    lj1Var.i(ue6.M0(2131748113, null), true, true);
                    if (wj1Var.e1 == null) {
                        wj1Var.e1 = new SpannableStringBuilder("l");
                        zn2 zn2Var = new zn2(2131231983, 0);
                        zn2Var.n = 1;
                        wj1Var.e1.setSpan(zn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) wj1Var.e1).append((CharSequence) mt0.w0(wj1Var.B0 - currentTime));
                    lj1Var.g(spannableStringBuilder, true);
                    h31 h31Var = wj1Var.P0;
                    if (h31Var != null) {
                        l21 l21Var = h31Var.e;
                        if ((l21Var instanceof o21) && l21Var.isAttachedToWindow()) {
                            jm9.q(null, null, 2131752925, new Object[]{mt0.w0(wj1Var.B0 - currentTime)}, ((o21) wj1Var.P0.e).b);
                        }
                    }
                    gl.r(cj1Var2);
                    gl.e3(cj1Var2, 1000L);
                    return;
                }
                lj1Var.g(null, true);
                if (wj1Var.M0) {
                    H = ue6.M0(2131748114, null);
                } else {
                    H = ue6.H(' ', "MonetizationStarsWithdraw", (int) wj1Var.N0);
                }
                lj1Var.i(i4b.Y0(false, H, wj1Var.H0), true, true);
                return;
        }
    }
}
