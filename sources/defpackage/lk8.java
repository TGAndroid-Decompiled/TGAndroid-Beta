package defpackage;

import android.view.View;
public final class lk8 implements View.OnClickListener {
    public final byte a;
    public final mk8 b;
    public final Runnable c;

    public lk8(mk8 mk8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mk8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                wsa wsaVar = mk8Var.d;
                if (wsaVar.I) {
                    mk8Var.I = runnable;
                    wsaVar.a(true);
                    return;
                }
                return;
            default:
                wsa wsaVar2 = mk8Var.d;
                if (wsaVar2.I) {
                    mk8Var.I = runnable;
                    wsaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
