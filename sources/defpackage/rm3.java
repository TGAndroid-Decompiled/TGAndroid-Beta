package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class rm3 implements Runnable {
    public final byte a;
    public final sm3 b;

    public rm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = sm3Var.i0;
                Context context = sm3Var.getContext();
                i = ((e) zm3Var).currentAccount;
                zm3Var.showDialog(new gb6(3, i, null, context, zm3Var));
                return;
            default:
                zm3 zm3Var2 = sm3Var.i0;
                vl3 vl3Var = zm3Var2.Q0;
                if (vl3Var != null) {
                    vl3Var.dismiss();
                    zm3Var2.Q0 = null;
                    return;
                }
                return;
        }
    }
}
