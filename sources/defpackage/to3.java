package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class to3 implements Runnable {
    public final byte a;
    public final uo3 b;

    public to3(uo3 uo3Var, byte b) {
        this.a = b;
        this.b = uo3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        uo3 uo3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = uo3Var.i0;
                Context context = uo3Var.getContext();
                i = ((e) bp3Var).currentAccount;
                bp3Var.showDialog(new ig6(3, i, null, context, bp3Var));
                return;
            default:
                bp3 bp3Var2 = uo3Var.i0;
                vn3 vn3Var = bp3Var2.Q0;
                if (vn3Var != null) {
                    vn3Var.dismiss();
                    bp3Var2.Q0 = null;
                    return;
                }
                return;
        }
    }
}
