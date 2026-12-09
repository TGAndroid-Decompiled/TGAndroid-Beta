package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class tl3 implements Runnable {
    public final byte a;
    public final ul3 b;

    public tl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = ul3Var.e0;
                Context context = ul3Var.getContext();
                i = ((e) bm3Var).currentAccount;
                bm3Var.showDialog(new fa6(3, i, null, context, bm3Var));
                return;
            default:
                bm3 bm3Var2 = ul3Var.e0;
                vk3 vk3Var = bm3Var2.N0;
                if (vk3Var != null) {
                    vk3Var.dismiss();
                    bm3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
