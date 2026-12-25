package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class gu6 implements Runnable {
    public final byte a;
    public final ku6 b;

    public gu6(ku6 ku6Var, byte b) {
        this.a = b;
        this.b = ku6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ku6 ku6Var = this.b;
        switch (b) {
            case 0:
                ku6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                bv6 bv6Var = ku6Var.w;
                i = ((e) bv6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                bv6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                bv6 bv6Var2 = ku6Var.w;
                bv6Var2.a2(0, true, null, true);
                bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                return;
            case 3:
                bv6 bv6Var3 = ku6Var.w;
                bv6Var3.a2(0, true, null, true);
                bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                return;
            default:
                ku6Var.b.setLoading(false);
                return;
        }
    }
}
