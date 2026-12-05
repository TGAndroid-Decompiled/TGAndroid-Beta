package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class ei3 implements Runnable {
    public final byte a;
    public final gk3 b;

    public ei3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = gk3Var.P0;
                if (rl3Var.M && rl3Var.v3().H()) {
                    rl3Var.F0.h();
                    return;
                } else {
                    rl3Var.R4(true, true);
                    return;
                }
            case 1:
                gk3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                rl3 rl3Var2 = gk3Var.P0;
                i = ((e) rl3Var2).currentAccount;
                bundle.putLong("dialog_id", nic.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                rl3Var2.presentFragment(new pq6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                rl3 rl3Var3 = gk3Var.P0;
                i2 = ((e) rl3Var3).currentAccount;
                bundle2.putLong("dialog_id", nic.h(i2).e());
                bundle2.putInt("type", 1);
                rl3Var3.presentFragment(new pq6(bundle2, null));
                return;
        }
    }
}
