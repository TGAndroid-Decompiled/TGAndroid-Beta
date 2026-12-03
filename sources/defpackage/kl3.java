package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class kl3 implements Runnable {
    public final byte a;
    public final ll3 b;

    public kl3(ll3 ll3Var, byte b) {
        this.a = b;
        this.b = ll3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ll3 ll3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var = ll3Var.y0;
                Context context = ll3Var.getContext();
                i = ((e) sl3Var).currentAccount;
                sl3Var.showDialog(new k86(3, i, null, context, sl3Var));
                return;
            default:
                sl3 sl3Var2 = ll3Var.y0;
                mk3 mk3Var = sl3Var2.N0;
                if (mk3Var != null) {
                    mk3Var.dismiss();
                    sl3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
