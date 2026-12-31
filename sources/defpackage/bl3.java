package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class bl3 implements Runnable {
    public final byte a;
    public final cl3 b;

    public bl3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = cl3Var.i0;
                Context context = cl3Var.getContext();
                i = ((e) jl3Var).currentAccount;
                jl3Var.showDialog(new z76(3, i, null, context, jl3Var));
                return;
            default:
                jl3 jl3Var2 = cl3Var.i0;
                gk3 gk3Var = jl3Var2.Q0;
                if (gk3Var != null) {
                    gk3Var.dismiss();
                    jl3Var2.Q0 = null;
                    return;
                }
                return;
        }
    }
}
