package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class sm3 implements Runnable {
    public final byte a;
    public final to3 b;

    public sm3(to3 to3Var, byte b) {
        this.a = b;
        this.b = to3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        to3 to3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = to3Var.S0;
                if (eq3Var.P && eq3Var.C3().H()) {
                    eq3Var.I0.h();
                    return;
                } else {
                    eq3Var.Z4(true, true);
                    return;
                }
            case 1:
                to3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                eq3 eq3Var2 = to3Var.S0;
                i = ((e) eq3Var2).currentAccount;
                bundle.putLong("dialog_id", yuc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                eq3Var2.presentFragment(new qz6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                eq3 eq3Var3 = to3Var.S0;
                i2 = ((e) eq3Var3).currentAccount;
                bundle2.putLong("dialog_id", yuc.h(i2).e());
                bundle2.putInt("type", 1);
                eq3Var3.presentFragment(new qz6(bundle2, null));
                return;
        }
    }
}
