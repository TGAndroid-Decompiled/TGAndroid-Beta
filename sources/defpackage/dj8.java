package defpackage;

import android.view.View;
public final class dj8 implements View.OnClickListener {
    public final byte a;
    public final ej8 b;
    public final Runnable c;

    public dj8(ej8 ej8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ej8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ej8 ej8Var = this.b;
        switch (b) {
            case 0:
                kra kraVar = ej8Var.d;
                if (kraVar.I) {
                    ej8Var.I = runnable;
                    kraVar.a(true);
                    return;
                }
                return;
            default:
                kra kraVar2 = ej8Var.d;
                if (kraVar2.I) {
                    ej8Var.I = runnable;
                    kraVar2.a(true);
                    return;
                }
                return;
        }
    }
}
