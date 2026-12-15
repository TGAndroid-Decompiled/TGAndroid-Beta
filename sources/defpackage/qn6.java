package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class qn6 implements Runnable {
    public final byte a;
    public final vn6 b;

    public qn6(vn6 vn6Var, byte b) {
        this.a = b;
        this.b = vn6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        vn6 vn6Var = this.b;
        switch (b) {
            case 0:
                vn6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                lo6 lo6Var = vn6Var.w;
                i = ((e) lo6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                lo6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                lo6 lo6Var2 = vn6Var.w;
                lo6Var2.L1(0, true, null, true);
                lo6Var2.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, null));
                return;
            case 3:
                lo6 lo6Var3 = vn6Var.w;
                lo6Var3.L1(0, true, null, true);
                lo6Var3.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, null));
                return;
            default:
                vn6Var.b.setLoading(false);
                return;
        }
    }
}
