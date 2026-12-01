package defpackage;

import android.view.View;
public final class ni8 implements View.OnClickListener {
    public final byte a;
    public final oi8 b;
    public final Runnable c;

    public ni8(oi8 oi8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = oi8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                uqa uqaVar = oi8Var.d;
                if (uqaVar.I) {
                    oi8Var.I = runnable;
                    uqaVar.a(true);
                    return;
                }
                return;
            default:
                uqa uqaVar2 = oi8Var.d;
                if (uqaVar2.I) {
                    oi8Var.I = runnable;
                    uqaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
