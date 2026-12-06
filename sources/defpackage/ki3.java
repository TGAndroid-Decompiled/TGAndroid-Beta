package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class ki3 implements Runnable {
    public final byte a;
    public final mk3 b;

    public ki3(mk3 mk3Var, byte b) {
        this.a = b;
        this.b = mk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        mk3 mk3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = mk3Var.P0;
                if (xl3Var.M && xl3Var.u3().H()) {
                    xl3Var.F0.h();
                    return;
                } else {
                    xl3Var.R4(true, true);
                    return;
                }
            case 1:
                mk3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                xl3 xl3Var2 = mk3Var.P0;
                i = ((e) xl3Var2).currentAccount;
                bundle.putLong("dialog_id", uic.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                xl3Var2.presentFragment(new vq6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                xl3 xl3Var3 = mk3Var.P0;
                i2 = ((e) xl3Var3).currentAccount;
                bundle2.putLong("dialog_id", uic.h(i2).e());
                bundle2.putInt("type", 1);
                xl3Var3.presentFragment(new vq6(bundle2, null));
                return;
        }
    }
}
