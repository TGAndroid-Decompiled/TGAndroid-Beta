package defpackage;

import android.view.View;
public final class ar9 implements View.OnClickListener {
    public final byte a;
    public final ry0 b;
    public final Runnable c;

    public ar9(ry0 ry0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ry0Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                ry0Var.dismiss();
                runnable.run();
                return;
            case 1:
                ry0Var.dismiss();
                runnable.run();
                return;
            default:
                ry0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
