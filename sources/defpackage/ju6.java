package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ju6 implements Runnable {
    public final byte a;
    public final nu6 b;

    public ju6(nu6 nu6Var, byte b) {
        this.a = b;
        this.b = nu6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        nu6 nu6Var = this.b;
        switch (b) {
            case 0:
                nu6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ev6 ev6Var = nu6Var.w;
                i = ((e) ev6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ev6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                ev6 ev6Var2 = nu6Var.w;
                ev6Var2.a2(0, true, null, true);
                ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                return;
            case 3:
                ev6 ev6Var3 = nu6Var.w;
                ev6Var3.a2(0, true, null, true);
                ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                return;
            default:
                nu6Var.b.setLoading(false);
                return;
        }
    }
}
