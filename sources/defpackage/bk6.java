package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class bk6 implements Runnable {
    public final byte a;
    public final fk6 b;

    public bk6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                fk6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                xk6 xk6Var = fk6Var.w;
                i = ((e) xk6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                xk6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                xk6 xk6Var2 = fk6Var.w;
                xk6Var2.J1(0, true, null, true);
                xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                return;
            case 3:
                xk6 xk6Var3 = fk6Var.w;
                xk6Var3.J1(0, true, null, true);
                xk6Var3.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                return;
            default:
                fk6Var.b.setLoading(false);
                return;
        }
    }
}
