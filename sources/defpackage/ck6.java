package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ck6 implements Runnable {
    public final byte a;
    public final gk6 b;

    public ck6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                gk6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                yk6 yk6Var = gk6Var.w;
                i = ((e) yk6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                yk6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                yk6 yk6Var2 = gk6Var.w;
                yk6Var2.I1(0, true, null, true);
                yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                return;
            case 3:
                yk6 yk6Var3 = gk6Var.w;
                yk6Var3.I1(0, true, null, true);
                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                return;
            default:
                gk6Var.b.setLoading(false);
                return;
        }
    }
}
