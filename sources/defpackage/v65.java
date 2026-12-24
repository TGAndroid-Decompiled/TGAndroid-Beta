package defpackage;

import android.view.View;
public final class v65 implements View.OnClickListener {
    public final byte a;
    public final z65 b;
    public final Runnable c;

    public v65(z65 z65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = z65Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.c(runnable);
                return;
            default:
                z65Var.c(runnable);
                return;
        }
    }
}
