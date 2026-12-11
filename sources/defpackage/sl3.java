package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class sl3 implements Runnable {
    public final byte a;
    public final tl3 b;

    public sl3(tl3 tl3Var, byte b) {
        this.a = b;
        this.b = tl3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        tl3 tl3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = tl3Var.e0;
                Context context = tl3Var.getContext();
                i = ((e) am3Var).currentAccount;
                am3Var.showDialog(new da6(3, i, null, context, am3Var));
                return;
            default:
                am3 am3Var2 = tl3Var.e0;
                uk3 uk3Var = am3Var2.N0;
                if (uk3Var != null) {
                    uk3Var.dismiss();
                    am3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
