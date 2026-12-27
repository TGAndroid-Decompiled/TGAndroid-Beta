package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class rp3 implements Runnable {
    public final byte a;
    public final sp3 b;

    public rp3(sp3 sp3Var, byte b) {
        this.a = b;
        this.b = sp3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        sp3 sp3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var = sp3Var.i0;
                Context context = sp3Var.getContext();
                i = ((e) zp3Var).currentAccount;
                zp3Var.showDialog(new kh6(3, i, null, context, zp3Var));
                return;
            default:
                zp3 zp3Var2 = sp3Var.i0;
                to3 to3Var = zp3Var2.Q0;
                if (to3Var != null) {
                    to3Var.dismiss();
                    zp3Var2.Q0 = null;
                    return;
                }
                return;
        }
    }
}
