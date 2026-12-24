package defpackage;

import android.view.View;
public final class tx9 implements View.OnClickListener {
    public final byte a;
    public final i01 b;
    public final Runnable c;

    public tx9(i01 i01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = i01Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                i01Var.dismiss();
                runnable.run();
                return;
            case 1:
                i01Var.dismiss();
                runnable.run();
                return;
            default:
                i01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
