package defpackage;

import android.view.View;
public final class sk8 implements View.OnClickListener {
    public final byte a;
    public final tk8 b;
    public final Runnable c;

    public sk8(tk8 tk8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = tk8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                jta jtaVar = tk8Var.d;
                if (jtaVar.I) {
                    tk8Var.I = runnable;
                    jtaVar.a(true);
                    return;
                }
                return;
            default:
                jta jtaVar2 = tk8Var.d;
                if (jtaVar2.I) {
                    tk8Var.I = runnable;
                    jtaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
