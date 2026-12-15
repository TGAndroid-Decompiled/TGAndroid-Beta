package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class nn6 implements Runnable {
    public final byte a;
    public final sn6 b;

    public nn6(sn6 sn6Var, byte b) {
        this.a = b;
        this.b = sn6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        sn6 sn6Var = this.b;
        switch (b) {
            case 0:
                sn6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                io6 io6Var = sn6Var.w;
                i = ((e) io6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                io6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                io6 io6Var2 = sn6Var.w;
                io6Var2.L1(0, true, null, true);
                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                return;
            case 3:
                io6 io6Var3 = sn6Var.w;
                io6Var3.L1(0, true, null, true);
                io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                return;
            default:
                sn6Var.b.setLoading(false);
                return;
        }
    }
}
