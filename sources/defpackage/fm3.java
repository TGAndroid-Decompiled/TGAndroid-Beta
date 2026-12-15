package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class fm3 implements Runnable {
    public final byte a;
    public final gm3 b;

    public fm3(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = gm3Var.f0;
                Context context = gm3Var.getContext();
                i = ((e) nm3Var).currentAccount;
                nm3Var.showDialog(new za6(3, i, null, context, nm3Var));
                return;
            default:
                nm3 nm3Var2 = gm3Var.f0;
                hl3 hl3Var = nm3Var2.N0;
                if (hl3Var != null) {
                    hl3Var.dismiss();
                    nm3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
