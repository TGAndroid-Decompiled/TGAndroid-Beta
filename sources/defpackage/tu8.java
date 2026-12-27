package defpackage;

import android.view.View;
public final class tu8 implements View.OnClickListener {
    public final byte a;
    public final uu8 b;
    public final Runnable c;

    public tu8(uu8 uu8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uu8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                w4b w4bVar = uu8Var.d;
                if (w4bVar.L) {
                    uu8Var.L = runnable;
                    w4bVar.a(true);
                    return;
                }
                return;
            default:
                w4b w4bVar2 = uu8Var.d;
                if (w4bVar2.L) {
                    uu8Var.L = runnable;
                    w4bVar2.a(true);
                    return;
                }
                return;
        }
    }
}
