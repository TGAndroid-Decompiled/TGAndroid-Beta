package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class pi3 implements Runnable {
    public final byte a;
    public final pk3 b;

    public pi3(pk3 pk3Var, byte b) {
        this.a = b;
        this.b = pk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = pk3Var.P0;
                if (am3Var.M && am3Var.v3().H()) {
                    am3Var.F0.h();
                    return;
                } else {
                    am3Var.S4(true, true);
                    return;
                }
            case 1:
                pk3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                am3 am3Var2 = pk3Var.P0;
                i = ((e) am3Var2).currentAccount;
                bundle.putLong("dialog_id", djc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                am3Var2.presentFragment(new zr6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                am3 am3Var3 = pk3Var.P0;
                i2 = ((e) am3Var3).currentAccount;
                bundle2.putLong("dialog_id", djc.h(i2).e());
                bundle2.putInt("type", 1);
                am3Var3.presentFragment(new zr6(bundle2, null));
                return;
        }
    }
}
