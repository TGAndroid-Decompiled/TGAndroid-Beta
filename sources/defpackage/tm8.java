package defpackage;

import android.view.View;
public final class tm8 implements View.OnClickListener {
    public final byte a;
    public final um8 b;
    public final Runnable c;

    public tm8(um8 um8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = um8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        um8 um8Var = this.b;
        switch (b) {
            case 0:
                lva lvaVar = um8Var.d;
                if (lvaVar.I) {
                    um8Var.I = runnable;
                    lvaVar.a(true);
                    return;
                }
                return;
            default:
                lva lvaVar2 = um8Var.d;
                if (lvaVar2.I) {
                    um8Var.I = runnable;
                    lvaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
