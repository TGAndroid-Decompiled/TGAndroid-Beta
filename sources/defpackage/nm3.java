package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class nm3 implements Runnable {
    public final byte a;
    public final oo3 b;

    public nm3(oo3 oo3Var, byte b) {
        this.a = b;
        this.b = oo3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        oo3 oo3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var = oo3Var.S0;
                if (zp3Var.P && zp3Var.C3().H()) {
                    zp3Var.I0.h();
                    return;
                } else {
                    zp3Var.Z4(true, true);
                    return;
                }
            case 1:
                oo3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                zp3 zp3Var2 = oo3Var.S0;
                i = ((e) zp3Var2).currentAccount;
                bundle.putLong("dialog_id", mfe.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                zp3Var2.presentFragment(new xz6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                zp3 zp3Var3 = oo3Var.S0;
                i2 = ((e) zp3Var3).currentAccount;
                bundle2.putLong("dialog_id", mfe.h(i2).e());
                bundle2.putInt("type", 1);
                zp3Var3.presentFragment(new xz6(bundle2, null));
                return;
        }
    }
}
