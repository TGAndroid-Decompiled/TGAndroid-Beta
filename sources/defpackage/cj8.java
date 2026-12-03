package defpackage;

import android.view.View;
public final class cj8 implements View.OnClickListener {
    public final byte a;
    public final dj8 b;
    public final Runnable c;

    public cj8(dj8 dj8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dj8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                jra jraVar = dj8Var.d;
                if (jraVar.I) {
                    dj8Var.I = runnable;
                    jraVar.a(true);
                    return;
                }
                return;
            default:
                jra jraVar2 = dj8Var.d;
                if (jraVar2.I) {
                    dj8Var.I = runnable;
                    jraVar2.a(true);
                    return;
                }
                return;
        }
    }
}
