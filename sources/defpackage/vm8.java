package defpackage;

import android.view.View;
public final class vm8 implements View.OnClickListener {
    public final byte a;
    public final wm8 b;
    public final Runnable c;

    public vm8(wm8 wm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wm8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                nva nvaVar = wm8Var.d;
                if (nvaVar.I) {
                    wm8Var.I = runnable;
                    nvaVar.a(true);
                    return;
                }
                return;
            default:
                nva nvaVar2 = wm8Var.d;
                if (nvaVar2.I) {
                    wm8Var.I = runnable;
                    nvaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
