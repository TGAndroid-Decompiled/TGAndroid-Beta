package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class jl3 implements Runnable {
    public final byte a;
    public final kl3 b;

    public jl3(kl3 kl3Var, byte b) {
        this.a = b;
        this.b = kl3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        kl3 kl3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = kl3Var.y0;
                Context context = kl3Var.getContext();
                i = ((e) rl3Var).currentAccount;
                rl3Var.showDialog(new u86(3, i, null, context, rl3Var));
                return;
            default:
                rl3 rl3Var2 = kl3Var.y0;
                lk3 lk3Var = rl3Var2.N0;
                if (lk3Var != null) {
                    lk3Var.dismiss();
                    rl3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
