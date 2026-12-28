package defpackage;

import android.view.View;
public final class ho9 implements View.OnClickListener {
    public final byte a;
    public final dz0 b;
    public final Runnable c;

    public ho9(dz0 dz0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dz0Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.dismiss();
                runnable.run();
                return;
            case 1:
                dz0Var.dismiss();
                runnable.run();
                return;
            default:
                dz0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
