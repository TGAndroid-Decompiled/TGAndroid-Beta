package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class qk3 implements Runnable {
    public final byte a;
    public final rk3 b;

    public qk3(rk3 rk3Var, byte b) {
        this.a = b;
        this.b = rk3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = rk3Var.u0;
                Context context = rk3Var.getContext();
                i = ((e) yk3Var).currentAccount;
                yk3Var.showDialog(new o76(3, i, null, context, yk3Var));
                return;
            default:
                yk3 yk3Var2 = rk3Var.u0;
                sj3 sj3Var = yk3Var2.N0;
                if (sj3Var != null) {
                    sj3Var.dismiss();
                    yk3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
