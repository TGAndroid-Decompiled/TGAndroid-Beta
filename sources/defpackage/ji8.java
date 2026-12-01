package defpackage;

import android.view.View;
public final class ji8 implements View.OnClickListener {
    public final byte a;
    public final ki8 b;
    public final Runnable c;

    public ji8(ki8 ki8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ki8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ki8 ki8Var = this.b;
        switch (b) {
            case 0:
                qqa qqaVar = ki8Var.d;
                if (qqaVar.I) {
                    ki8Var.I = runnable;
                    qqaVar.a(true);
                    return;
                }
                return;
            default:
                qqa qqaVar2 = ki8Var.d;
                if (qqaVar2.I) {
                    ki8Var.I = runnable;
                    qqaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
