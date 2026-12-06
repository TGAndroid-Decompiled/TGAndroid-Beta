package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ml6 implements Runnable {
    public final byte a;
    public final rl6 b;

    public ml6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                im6 im6Var = rl6Var.w;
                i = ((e) im6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                im6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                im6 im6Var2 = rl6Var.w;
                im6Var2.J1(0, true, null, true);
                im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                return;
            case 3:
                im6 im6Var3 = rl6Var.w;
                im6Var3.J1(0, true, null, true);
                im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                return;
            default:
                rl6Var.b.setLoading(false);
                return;
        }
    }
}
