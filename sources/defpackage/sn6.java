package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class sn6 implements Runnable {
    public final byte a;
    public final xn6 b;

    public sn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                no6 no6Var = xn6Var.w;
                i = ((e) no6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                no6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                no6 no6Var2 = xn6Var.w;
                no6Var2.L1(0, true, null, true);
                no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                return;
            case 3:
                no6 no6Var3 = xn6Var.w;
                no6Var3.L1(0, true, null, true);
                no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                return;
            default:
                xn6Var.b.setLoading(false);
                return;
        }
    }
}
