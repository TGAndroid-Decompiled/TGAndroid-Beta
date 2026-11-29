package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class ph3 implements Runnable {
    public final byte a;
    public final pj3 b;

    public ph3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = pj3Var.P0;
                if (bl3Var.M && bl3Var.v3().H()) {
                    bl3Var.F0.h();
                    return;
                } else {
                    bl3Var.R4(true, true);
                    return;
                }
            case 1:
                pj3Var.P0.F0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                bl3 bl3Var2 = pj3Var.P0;
                i = ((e) bl3Var2).currentAccount;
                bundle.putLong("dialog_id", aec.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                bl3Var2.presentFragment(new co6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                bl3 bl3Var3 = pj3Var.P0;
                i2 = ((e) bl3Var3).currentAccount;
                bundle2.putLong("dialog_id", aec.h(i2).e());
                bundle2.putInt("type", 1);
                bl3Var3.presentFragment(new co6(bundle2, null));
                return;
        }
    }
}
