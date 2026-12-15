package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class gm3 implements Runnable {
    public final byte a;
    public final hm3 b;

    public gm3(hm3 hm3Var, byte b) {
        this.a = b;
        this.b = hm3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hm3 hm3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = hm3Var.f0;
                Context context = hm3Var.getContext();
                i = ((e) om3Var).currentAccount;
                om3Var.showDialog(new bb6(3, i, null, context, om3Var));
                return;
            default:
                om3 om3Var2 = hm3Var.f0;
                il3 il3Var = om3Var2.N0;
                if (il3Var != null) {
                    il3Var.dismiss();
                    om3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
