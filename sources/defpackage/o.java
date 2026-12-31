package defpackage;

import android.view.View;
public final class o implements View.OnClickListener {
    public final byte a;
    public final wx5 b;
    public final boolean c;
    public final Runnable d;

    public o(wx5 wx5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = wx5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                wx5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                wx5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
