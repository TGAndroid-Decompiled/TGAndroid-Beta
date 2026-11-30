package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class sg3 implements Runnable {
    public final byte a;
    public final ui3 b;

    public sg3(ui3 ui3Var, byte b) {
        this.a = b;
        this.b = ui3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ui3 ui3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = ui3Var.P0;
                if (gk3Var.M && gk3Var.u3().H()) {
                    gk3Var.F0.h();
                    return;
                } else {
                    gk3Var.Q4(true, true);
                    return;
                }
            case 1:
                ui3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                gk3 gk3Var2 = ui3Var.P0;
                i = ((e) gk3Var2).currentAccount;
                bundle.putLong("dialog_id", wec.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                gk3Var2.presentFragment(new lo6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                gk3 gk3Var3 = ui3Var.P0;
                i2 = ((e) gk3Var3).currentAccount;
                bundle2.putLong("dialog_id", wec.h(i2).e());
                bundle2.putInt("type", 1);
                gk3Var3.presentFragment(new lo6(bundle2, null));
                return;
        }
    }
}
