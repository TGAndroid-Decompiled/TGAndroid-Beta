package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class fm3 implements Runnable {
    public final byte a;
    public final hm3 b;

    public fm3(hm3 hm3Var, byte b) {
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
                om3Var.showDialog(new qb6(3, i, null, context, om3Var));
                return;
            default:
                om3 om3Var2 = hm3Var.f0;
                hl3 hl3Var = om3Var2.N0;
                if (hl3Var != null) {
                    hl3Var.dismiss();
                    om3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
