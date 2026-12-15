package defpackage;

import android.view.View;
public final class sm8 implements View.OnClickListener {
    public final byte a;
    public final tm8 b;
    public final Runnable c;

    public sm8(tm8 tm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = tm8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                kva kvaVar = tm8Var.d;
                if (kvaVar.I) {
                    tm8Var.I = runnable;
                    kvaVar.a(true);
                    return;
                }
                return;
            default:
                kva kvaVar2 = tm8Var.d;
                if (kvaVar2.I) {
                    tm8Var.I = runnable;
                    kvaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
