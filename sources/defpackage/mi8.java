package defpackage;

import android.view.View;
public final class mi8 implements View.OnClickListener {
    public final byte a;
    public final ni8 b;
    public final Runnable c;

    public mi8(ni8 ni8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ni8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ni8 ni8Var = this.b;
        switch (b) {
            case 0:
                tqa tqaVar = ni8Var.d;
                if (tqaVar.I) {
                    ni8Var.I = runnable;
                    tqaVar.a(true);
                    return;
                }
                return;
            default:
                tqa tqaVar2 = ni8Var.d;
                if (tqaVar2.I) {
                    ni8Var.I = runnable;
                    tqaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
