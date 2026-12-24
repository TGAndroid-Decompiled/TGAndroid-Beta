package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class um3 implements Runnable {
    public final byte a;
    public final vo3 b;

    public um3(vo3 vo3Var, byte b) {
        this.a = b;
        this.b = vo3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = vo3Var.S0;
                if (gq3Var.P && gq3Var.C3().H()) {
                    gq3Var.I0.h();
                    return;
                } else {
                    gq3Var.Z4(true, true);
                    return;
                }
            case 1:
                vo3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                gq3 gq3Var2 = vo3Var.S0;
                i = ((e) gq3Var2).currentAccount;
                bundle.putLong("dialog_id", hwc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                gq3Var2.presentFragment(new f07(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                gq3 gq3Var3 = vo3Var.S0;
                i2 = ((e) gq3Var3).currentAccount;
                bundle2.putLong("dialog_id", hwc.h(i2).e());
                bundle2.putInt("type", 1);
                gq3Var3.presentFragment(new f07(bundle2, null));
                return;
        }
    }
}
