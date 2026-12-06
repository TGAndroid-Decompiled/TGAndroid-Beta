package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class pl3 implements Runnable {
    public final byte a;
    public final ql3 b;

    public pl3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = ql3Var.e0;
                Context context = ql3Var.getContext();
                i = ((e) xl3Var).currentAccount;
                xl3Var.showDialog(new z86(3, i, null, context, xl3Var));
                return;
            default:
                xl3 xl3Var2 = ql3Var.e0;
                rk3 rk3Var = xl3Var2.N0;
                if (rk3Var != null) {
                    rk3Var.dismiss();
                    xl3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
