package defpackage;

import android.content.Context;
public final class ic9 extends oo4 {
    public final nc9 V;

    public ic9(nc9 nc9Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.V = nc9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        s97 s97Var;
        nc9 nc9Var = this.V;
        if (!nc9Var.I.isEmpty() && (s97Var = nc9Var.K) != null) {
            return bm.M(8.0f) + s97Var.getMeasuredHeight();
        }
        return 0;
    }
}
