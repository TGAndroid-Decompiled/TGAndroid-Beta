package defpackage;

import android.content.Context;
public final class t89 extends ln4 {
    public final y89 V;

    public t89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.V = y89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        o77 o77Var;
        y89 y89Var = this.V;
        if (!y89Var.I.isEmpty() && (o77Var = y89Var.K) != null) {
            return ol.M(8.0f) + o77Var.getMeasuredHeight();
        }
        return 0;
    }
}
