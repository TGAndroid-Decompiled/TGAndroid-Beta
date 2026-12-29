package defpackage;

import android.view.View;
public final class bo8 implements View.OnClickListener {
    public final byte a;
    public final co8 b;
    public final Runnable c;

    public bo8(co8 co8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = co8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        co8 co8Var = this.b;
        switch (b) {
            case 0:
                pva pvaVar = co8Var.d;
                if (pvaVar.L) {
                    co8Var.L = runnable;
                    pvaVar.a(true);
                    return;
                }
                return;
            default:
                pva pvaVar2 = co8Var.d;
                if (pvaVar2.L) {
                    co8Var.L = runnable;
                    pvaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
