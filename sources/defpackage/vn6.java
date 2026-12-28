package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class vn6 implements Runnable {
    public final byte a;
    public final zn6 b;

    public vn6(zn6 zn6Var, byte b) {
        this.a = b;
        this.b = zn6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                zn6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                po6 po6Var = zn6Var.w;
                i = ((e) po6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                po6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                po6 po6Var2 = zn6Var.w;
                po6Var2.a2(0, true, null, true);
                po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                return;
            case 3:
                po6 po6Var3 = zn6Var.w;
                po6Var3.a2(0, true, null, true);
                po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                return;
            default:
                zn6Var.b.setLoading(false);
                return;
        }
    }
}
