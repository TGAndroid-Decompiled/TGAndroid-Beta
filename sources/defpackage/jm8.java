package defpackage;

import android.view.View;
public final class jm8 implements View.OnClickListener {
    public final byte a;
    public final km8 b;
    public final Runnable c;

    public jm8(km8 km8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = km8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                vta vtaVar = km8Var.d;
                if (vtaVar.L) {
                    km8Var.L = runnable;
                    vtaVar.a(true);
                    return;
                }
                return;
            default:
                vta vtaVar2 = km8Var.d;
                if (vtaVar2.L) {
                    km8Var.L = runnable;
                    vtaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
