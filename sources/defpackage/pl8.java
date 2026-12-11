package defpackage;

import android.view.View;
public final class pl8 implements View.OnClickListener {
    public final byte a;
    public final ql8 b;
    public final Runnable c;

    public pl8(ql8 ql8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ql8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ql8 ql8Var = this.b;
        switch (b) {
            case 0:
                zta ztaVar = ql8Var.d;
                if (ztaVar.I) {
                    ql8Var.I = runnable;
                    ztaVar.a(true);
                    return;
                }
                return;
            default:
                zta ztaVar2 = ql8Var.d;
                if (ztaVar2.I) {
                    ql8Var.I = runnable;
                    ztaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
