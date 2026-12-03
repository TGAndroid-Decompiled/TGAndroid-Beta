package defpackage;

import android.content.Context;
public final class t89 extends mn4 {
    public final y89 V;

    public t89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.V = y89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        p77 p77Var;
        y89 y89Var = this.V;
        if (!y89Var.I.isEmpty() && (p77Var = y89Var.K) != null) {
            return pl.M(8.0f) + p77Var.getMeasuredHeight();
        }
        return 0;
    }
}
