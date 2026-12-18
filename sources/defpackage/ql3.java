package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class ql3 implements Runnable {
    public final byte a;
    public final qn3 b;

    public ql3(qn3 qn3Var, byte b) {
        this.a = b;
        this.b = qn3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = qn3Var.S0;
                if (bp3Var.P && bp3Var.C3().H()) {
                    bp3Var.I0.h();
                    return;
                } else {
                    bp3Var.Z4(true, true);
                    return;
                }
            case 1:
                qn3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                bp3 bp3Var2 = qn3Var.S0;
                i = ((e) bp3Var2).currentAccount;
                bundle.putLong("dialog_id", ztc.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                bp3Var2.presentFragment(new uy6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                bp3 bp3Var3 = qn3Var.S0;
                i2 = ((e) bp3Var3).currentAccount;
                bundle2.putLong("dialog_id", ztc.h(i2).e());
                bundle2.putInt("type", 1);
                bp3Var3.presentFragment(new uy6(bundle2, null));
                return;
        }
    }
}
