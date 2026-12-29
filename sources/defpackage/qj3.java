package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class qj3 implements Runnable {
    public final byte a;
    public final rl3 b;

    public qj3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                an3 an3Var = rl3Var.S0;
                if (an3Var.P && an3Var.C3().H()) {
                    an3Var.I0.h();
                    return;
                } else {
                    an3Var.Z4(true, true);
                    return;
                }
            case 1:
                rl3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                an3 an3Var2 = rl3Var.S0;
                i = ((e) an3Var2).currentAccount;
                bundle.putLong("dialog_id", t9f.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                an3Var2.presentFragment(new gu6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                an3 an3Var3 = rl3Var.S0;
                i2 = ((e) an3Var3).currentAccount;
                bundle2.putLong("dialog_id", t9f.h(i2).e());
                bundle2.putInt("type", 1);
                an3Var3.presentFragment(new gu6(bundle2, null));
                return;
        }
    }
}
