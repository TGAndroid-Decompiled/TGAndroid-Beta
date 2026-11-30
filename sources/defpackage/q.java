package defpackage;

import android.view.View;
public final class q implements View.OnClickListener {
    public final byte a;
    public final jw5 b;
    public final boolean c;
    public final Runnable d;

    public q(jw5 jw5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = jw5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                jw5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                jw5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
