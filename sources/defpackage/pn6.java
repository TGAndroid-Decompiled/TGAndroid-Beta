package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class pn6 implements Runnable {
    public final byte a;
    public final un6 b;

    public pn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                un6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ko6 ko6Var = un6Var.w;
                i = ((e) ko6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ko6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                ko6 ko6Var2 = un6Var.w;
                ko6Var2.L1(0, true, null, true);
                ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                return;
            case 3:
                ko6 ko6Var3 = un6Var.w;
                ko6Var3.L1(0, true, null, true);
                ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                return;
            default:
                un6Var.b.setLoading(false);
                return;
        }
    }
}
