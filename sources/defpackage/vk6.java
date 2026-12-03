package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class vk6 implements Runnable {
    public final byte a;
    public final zk6 b;

    public vk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                rl6 rl6Var = zk6Var.w;
                i = ((e) rl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                rl6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                rl6 rl6Var2 = zk6Var.w;
                rl6Var2.J1(0, true, null, true);
                rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                return;
            case 3:
                rl6 rl6Var3 = zk6Var.w;
                rl6Var3.J1(0, true, null, true);
                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                return;
            default:
                zk6Var.b.setLoading(false);
                return;
        }
    }
}
