package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class pg3 implements Runnable {
    public final byte a;
    public final ri3 b;

    public pg3(ri3 ri3Var, byte b) {
        this.a = b;
        this.b = ri3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ri3 ri3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = ri3Var.P0;
                if (dk3Var.M && dk3Var.u3().H()) {
                    dk3Var.F0.h();
                    return;
                } else {
                    dk3Var.Q4(true, true);
                    return;
                }
            case 1:
                ri3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                dk3 dk3Var2 = ri3Var.P0;
                i = ((e) dk3Var2).currentAccount;
                bundle.putLong("dialog_id", pdc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                dk3Var2.presentFragment(new jn6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                dk3 dk3Var3 = ri3Var.P0;
                i2 = ((e) dk3Var3).currentAccount;
                bundle2.putLong("dialog_id", pdc.h(i2).e());
                bundle2.putInt("type", 1);
                dk3Var3.presentFragment(new jn6(bundle2, null));
                return;
        }
    }
}
