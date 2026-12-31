package defpackage;

import android.view.View;
public final class kk9 implements View.OnClickListener {
    public final byte a;
    public final sy0 b;
    public final Runnable c;

    public kk9(sy0 sy0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = sy0Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.dismiss();
                runnable.run();
                return;
            case 1:
                sy0Var.dismiss();
                runnable.run();
                return;
            default:
                sy0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
