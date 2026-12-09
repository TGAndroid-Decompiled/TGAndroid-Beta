package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class qi3 implements Runnable {
    public final byte a;
    public final qk3 b;

    public qi3(qk3 qk3Var, byte b) {
        this.a = b;
        this.b = qk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        qk3 qk3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = qk3Var.P0;
                if (bm3Var.M && bm3Var.u3().H()) {
                    bm3Var.F0.h();
                    return;
                } else {
                    bm3Var.R4(true, true);
                    return;
                }
            case 1:
                qk3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                bm3 bm3Var2 = qk3Var.P0;
                i = ((e) bm3Var2).currentAccount;
                bundle.putLong("dialog_id", njc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                bm3Var2.presentFragment(new as6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                bm3 bm3Var3 = qk3Var.P0;
                i2 = ((e) bm3Var3).currentAccount;
                bundle2.putLong("dialog_id", njc.h(i2).e());
                bundle2.putInt("type", 1);
                bm3Var3.presentFragment(new as6(bundle2, null));
                return;
        }
    }
}
