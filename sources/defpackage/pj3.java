package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class pj3 implements Runnable {
    public final byte a;
    public final ql3 b;

    public pj3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = ql3Var.S0;
                if (zm3Var.P && zm3Var.C3().H()) {
                    zm3Var.I0.h();
                    return;
                } else {
                    zm3Var.Z4(true, true);
                    return;
                }
            case 1:
                ql3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                zm3 zm3Var2 = ql3Var.S0;
                i = ((e) zm3Var2).currentAccount;
                bundle.putLong("dialog_id", b6f.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                zm3Var2.presentFragment(new zs6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                zm3 zm3Var3 = ql3Var.S0;
                i2 = ((e) zm3Var3).currentAccount;
                bundle2.putLong("dialog_id", b6f.h(i2).e());
                bundle2.putInt("type", 1);
                zm3Var3.presentFragment(new zs6(bundle2, null));
                return;
        }
    }
}
