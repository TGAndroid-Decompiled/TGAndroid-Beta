package defpackage;

import android.view.View;
public final class tw9 implements View.OnClickListener {
    public final byte a;
    public final h01 b;
    public final Runnable c;

    public tw9(h01 h01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = h01Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                h01Var.dismiss();
                runnable.run();
                return;
            case 1:
                h01Var.dismiss();
                runnable.run();
                return;
            default:
                h01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
