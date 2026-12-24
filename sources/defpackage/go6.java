package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class go6 implements Runnable {
    public final byte a;
    public final ko6 b;

    public go6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                cp6 cp6Var = ko6Var.w;
                i = ((e) cp6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                cp6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                cp6 cp6Var2 = ko6Var.w;
                cp6Var2.T1(0, true, null, true);
                cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                return;
            case 3:
                cp6 cp6Var3 = ko6Var.w;
                cp6Var3.T1(0, true, null, true);
                cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                return;
            default:
                ko6Var.b.setLoading(false);
                return;
        }
    }
}
