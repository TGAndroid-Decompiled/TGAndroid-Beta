package defpackage;

import android.view.View;
public final class o implements View.OnClickListener {
    public final byte a;
    public final h16 b;
    public final boolean c;
    public final Runnable d;

    public o(h16 h16Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = h16Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                h16Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                h16Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
