package defpackage;

import android.view.View;
public final class dp9 implements View.OnClickListener {
    public final byte a;
    public final vy0 b;
    public final Runnable c;

    public dp9(vy0 vy0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = vy0Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.dismiss();
                runnable.run();
                return;
            case 1:
                vy0Var.dismiss();
                runnable.run();
                return;
            default:
                vy0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
