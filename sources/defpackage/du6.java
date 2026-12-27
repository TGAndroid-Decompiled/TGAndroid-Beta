package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class du6 implements Runnable {
    public final byte a;
    public final hu6 b;

    public du6(hu6 hu6Var, byte b) {
        this.a = b;
        this.b = hu6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hu6 hu6Var = this.b;
        switch (b) {
            case 0:
                hu6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                xu6 xu6Var = hu6Var.w;
                i = ((e) xu6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                xu6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                xu6 xu6Var2 = hu6Var.w;
                xu6Var2.a2(0, true, null, true);
                xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                return;
            case 3:
                xu6 xu6Var3 = hu6Var.w;
                xu6Var3.a2(0, true, null, true);
                xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                return;
            default:
                hu6Var.b.setLoading(false);
                return;
        }
    }
}
