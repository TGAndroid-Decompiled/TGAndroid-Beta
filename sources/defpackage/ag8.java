package defpackage;

import android.view.View;
public final class ag8 implements View.OnClickListener {
    public final byte a;
    public final bg8 b;
    public final Runnable c;

    public ag8(bg8 bg8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bg8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        bg8 bg8Var = this.b;
        switch (b) {
            case 0:
                foa foaVar = bg8Var.d;
                if (foaVar.I) {
                    bg8Var.I = runnable;
                    foaVar.a(true);
                    return;
                }
                return;
            default:
                foa foaVar2 = bg8Var.d;
                if (foaVar2.I) {
                    bg8Var.I = runnable;
                    foaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
