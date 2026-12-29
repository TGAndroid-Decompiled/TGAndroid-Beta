package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class qo6 implements Runnable {
    public final byte a;
    public final uo6 b;

    public qo6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                uo6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                kp6 kp6Var = uo6Var.w;
                i = ((e) kp6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                kp6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                kp6 kp6Var2 = uo6Var.w;
                kp6Var2.a2(0, true, null, true);
                kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                return;
            case 3:
                kp6 kp6Var3 = uo6Var.w;
                kp6Var3.a2(0, true, null, true);
                kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                return;
            default:
                uo6Var.b.setLoading(false);
                return;
        }
    }
}
