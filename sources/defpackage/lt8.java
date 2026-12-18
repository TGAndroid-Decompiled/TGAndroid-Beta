package defpackage;

import android.view.View;
public final class lt8 implements View.OnClickListener {
    public final byte a;
    public final mt8 b;
    public final Runnable c;

    public lt8(mt8 mt8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mt8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                i3b i3bVar = mt8Var.d;
                if (i3bVar.L) {
                    mt8Var.L = runnable;
                    i3bVar.a(true);
                    return;
                }
                return;
            default:
                i3b i3bVar2 = mt8Var.d;
                if (i3bVar2.L) {
                    mt8Var.L = runnable;
                    i3bVar2.a(true);
                    return;
                }
                return;
        }
    }
}
