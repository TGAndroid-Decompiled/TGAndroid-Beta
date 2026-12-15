package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class bj3 implements Runnable {
    public final byte a;
    public final cl3 b;

    public bj3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = cl3Var.P0;
                if (nm3Var.M && nm3Var.v3().H()) {
                    nm3Var.F0.h();
                    return;
                } else {
                    nm3Var.S4(true, true);
                    return;
                }
            case 1:
                cl3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                nm3 nm3Var2 = cl3Var.P0;
                i = ((e) nm3Var2).currentAccount;
                bundle.putLong("dialog_id", wkc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                nm3Var2.presentFragment(new us6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                nm3 nm3Var3 = cl3Var.P0;
                i2 = ((e) nm3Var3).currentAccount;
                bundle2.putLong("dialog_id", wkc.h(i2).e());
                bundle2.putInt("type", 1);
                nm3Var3.presentFragment(new us6(bundle2, null));
                return;
        }
    }
}
