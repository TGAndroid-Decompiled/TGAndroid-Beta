package defpackage;

import android.view.View;
public final class cw9 implements View.OnClickListener {
    public final byte a;
    public final jz0 b;
    public final Runnable c;

    public cw9(jz0 jz0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jz0Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                jz0Var.dismiss();
                runnable.run();
                return;
            case 1:
                jz0Var.dismiss();
                runnable.run();
                return;
            default:
                jz0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
