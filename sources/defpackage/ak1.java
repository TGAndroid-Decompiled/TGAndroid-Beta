package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class ak1 implements Runnable {
    public final byte a;
    public final vk1 b;
    public final int c;

    public ak1(vk1 vk1Var, int i, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                v11.u(vk1Var.getContext(), fi6.M0(i, null));
                return;
            case 1:
                ak1 ak1Var = vk1Var.f1;
                gu0 gu0Var = vk1Var.O0;
                e41.e();
                if (vk1Var.D0.amount < ij7.s1(i).n4.z2.f()) {
                    vk1Var.M0 = true;
                    f = vk1Var.D0.amount;
                    vk1Var.N0 = f;
                } else {
                    vk1Var.M0 = false;
                    f = ij7.s1(i).n4.z2.f();
                    vk1Var.N0 = f;
                }
                vk1Var.L0 = true;
                gu0Var.setText(Long.toString(f));
                gu0Var.setSelection(gu0Var.getText().length());
                vk1Var.L0 = false;
                bm.r(ak1Var);
                ak1Var.run();
                return;
            default:
                ak1 ak1Var2 = vk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                kk1 kk1Var = vk1Var.G0;
                if (vk1Var.N0 <= 0 && vk1Var.B0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                kk1Var.setEnabled(z);
                if (currentTime < vk1Var.B0) {
                    kk1Var.i(fi6.M0(2131748078, null), true, true);
                    if (vk1Var.e1 == null) {
                        vk1Var.e1 = new SpannableStringBuilder("l");
                        ip2 ip2Var = new ip2(2131231985, 0);
                        ip2Var.n = 1;
                        vk1Var.e1.setSpan(ip2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) vk1Var.e1).append((CharSequence) ju0.y0(vk1Var.B0 - currentTime));
                    kk1Var.g(spannableStringBuilder, true);
                    e41 e41Var = vk1Var.P0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            ms9.q(null, null, 2131752927, new Object[]{ju0.y0(vk1Var.B0 - currentTime)}, ((l31) vk1Var.P0.e).b);
                        }
                    }
                    bm.r(ak1Var2);
                    bm.g3(ak1Var2, 1000L);
                    return;
                }
                kk1Var.g(null, true);
                if (vk1Var.M0) {
                    H = fi6.M0(2131748079, null);
                } else {
                    H = fi6.H(' ', "MonetizationStarsWithdraw", (int) vk1Var.N0);
                }
                kk1Var.i(g9b.a1(false, H, vk1Var.H0), true, true);
                return;
        }
    }
}
