package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class vj3 implements Runnable {
    public final byte a;
    public final wj3 b;

    public vj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wj3 wj3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = wj3Var.o0;
                Context context = wj3Var.getContext();
                i = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new o56(3, i, null, context, dk3Var));
                return;
            default:
                dk3 dk3Var2 = wj3Var.o0;
                wi3 wi3Var = dk3Var2.N0;
                if (wi3Var != null) {
                    wi3Var.dismiss();
                    dk3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
