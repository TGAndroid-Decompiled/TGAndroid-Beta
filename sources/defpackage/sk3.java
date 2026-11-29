package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class sk3 implements Runnable {
    public final byte a;
    public final uk3 b;

    public sk3(uk3 uk3Var, byte b) {
        this.a = b;
        this.b = uk3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        uk3 uk3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = uk3Var.u0;
                Context context = uk3Var.getContext();
                i = ((e) bl3Var).currentAccount;
                bl3Var.showDialog(new j66(3, i, null, context, bl3Var));
                return;
            default:
                bl3 bl3Var2 = uk3Var.u0;
                uj3 uj3Var = bl3Var2.N0;
                if (uj3Var != null) {
                    uj3Var.dismiss();
                    bl3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
