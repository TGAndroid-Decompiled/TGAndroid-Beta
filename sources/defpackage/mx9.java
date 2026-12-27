package defpackage;

import android.view.View;
public final class mx9 implements View.OnClickListener {
    public final byte a;
    public final d01 b;
    public final Runnable c;

    public mx9(d01 d01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d01Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.dismiss();
                runnable.run();
                return;
            case 1:
                d01Var.dismiss();
                runnable.run();
                return;
            default:
                d01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
