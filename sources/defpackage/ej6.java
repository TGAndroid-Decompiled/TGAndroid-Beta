package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ej6 implements Runnable {
    public final byte a;
    public final jj6 b;

    public ej6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ak6 ak6Var = jj6Var.w;
                i = ((e) ak6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ak6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                ak6 ak6Var2 = jj6Var.w;
                ak6Var2.I1(0, true, null, true);
                ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                return;
            case 3:
                ak6 ak6Var3 = jj6Var.w;
                ak6Var3.I1(0, true, null, true);
                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                return;
            default:
                jj6Var.b.setLoading(false);
                return;
        }
    }
}
