package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class cj3 implements Runnable {
    public final byte a;
    public final dl3 b;

    public cj3(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = dl3Var.P0;
                if (om3Var.M && om3Var.v3().H()) {
                    om3Var.F0.h();
                    return;
                } else {
                    om3Var.S4(true, true);
                    return;
                }
            case 1:
                dl3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                om3 om3Var2 = dl3Var.P0;
                i = ((e) om3Var2).currentAccount;
                bundle.putLong("dialog_id", dlc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                om3Var2.presentFragment(new ws6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                om3 om3Var3 = dl3Var.P0;
                i2 = ((e) om3Var3).currentAccount;
                bundle2.putLong("dialog_id", dlc.h(i2).e());
                bundle2.putInt("type", 1);
                om3Var3.presentFragment(new ws6(bundle2, null));
                return;
        }
    }
}
