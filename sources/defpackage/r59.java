package defpackage;

import android.content.Context;
public final class r59 extends pl4 {
    public final w59 V;

    public r59(w59 w59Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.V = w59Var;
    }

    @Override
    public final int getAdditionalHeight() {
        u47 u47Var;
        w59 w59Var = this.V;
        if (!w59Var.I.isEmpty() && (u47Var = w59Var.K) != null) {
            return gl.M(8.0f) + u47Var.getMeasuredHeight();
        }
        return 0;
    }
}
