package defpackage;

import android.content.Context;
public final class ba9 extends vn4 {
    public final ga9 V;

    public ba9(ga9 ga9Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.V = ga9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        z77 z77Var;
        ga9 ga9Var = this.V;
        if (!ga9Var.I.isEmpty() && (z77Var = ga9Var.K) != null) {
            return pl.M(8.0f) + z77Var.getMeasuredHeight();
        }
        return 0;
    }
}
