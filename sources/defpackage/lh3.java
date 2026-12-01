package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class lh3 implements Runnable {
    public final byte a;
    public final nj3 b;

    public lh3(nj3 nj3Var, byte b) {
        this.a = b;
        this.b = nj3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        nj3 nj3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = nj3Var.P0;
                if (yk3Var.M && yk3Var.u3().H()) {
                    yk3Var.F0.h();
                    return;
                } else {
                    yk3Var.Q4(true, true);
                    return;
                }
            case 1:
                nj3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                yk3 yk3Var2 = nj3Var.P0;
                i = ((e) yk3Var2).currentAccount;
                bundle.putLong("dialog_id", bgc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                yk3Var2.presentFragment(new kp6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                yk3 yk3Var3 = nj3Var.P0;
                i2 = ((e) yk3Var3).currentAccount;
                bundle2.putLong("dialog_id", bgc.h(i2).e());
                bundle2.putInt("type", 1);
                yk3Var3.presentFragment(new kp6(bundle2, null));
                return;
        }
    }
}
