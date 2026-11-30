package defpackage;

import android.view.View;
public final class ih8 implements View.OnClickListener {
    public final byte a;
    public final jh8 b;
    public final Runnable c;

    public ih8(jh8 jh8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jh8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jh8 jh8Var = this.b;
        switch (b) {
            case 0:
                mpa mpaVar = jh8Var.d;
                if (mpaVar.I) {
                    jh8Var.I = runnable;
                    mpaVar.a(true);
                    return;
                }
                return;
            default:
                mpa mpaVar2 = jh8Var.d;
                if (mpaVar2.I) {
                    jh8Var.I = runnable;
                    mpaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
