package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class sm6 implements Runnable {
    public final byte a;
    public final wm6 b;

    public sm6(wm6 wm6Var, byte b) {
        this.a = b;
        this.b = wm6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wm6 wm6Var = this.b;
        switch (b) {
            case 0:
                wm6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                nn6 nn6Var = wm6Var.w;
                i = ((e) nn6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                nn6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                nn6 nn6Var2 = wm6Var.w;
                nn6Var2.K1(0, true, null, true);
                nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                return;
            case 3:
                nn6 nn6Var3 = wm6Var.w;
                nn6Var3.K1(0, true, null, true);
                nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                return;
            default:
                wm6Var.b.setLoading(false);
                return;
        }
    }
}
