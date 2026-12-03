package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class fi3 implements Runnable {
    public final byte a;
    public final hk3 b;

    public fi3(hk3 hk3Var, byte b) {
        this.a = b;
        this.b = hk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var = hk3Var.P0;
                if (sl3Var.M && sl3Var.v3().H()) {
                    sl3Var.F0.h();
                    return;
                } else {
                    sl3Var.R4(true, true);
                    return;
                }
            case 1:
                hk3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                sl3 sl3Var2 = hk3Var.P0;
                i = ((e) sl3Var2).currentAccount;
                bundle.putLong("dialog_id", ygc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                sl3Var2.presentFragment(new eq6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                sl3 sl3Var3 = hk3Var.P0;
                i2 = ((e) sl3Var3).currentAccount;
                bundle2.putLong("dialog_id", ygc.h(i2).e());
                bundle2.putInt("type", 1);
                sl3Var3.presentFragment(new eq6(bundle2, null));
                return;
        }
    }
}
