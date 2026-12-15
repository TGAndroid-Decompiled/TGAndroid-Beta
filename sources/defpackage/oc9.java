package defpackage;

import android.content.Context;
public final class oc9 extends ro4 {
    public final tc9 V;

    public oc9(tc9 tc9Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.V = tc9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        y97 y97Var;
        tc9 tc9Var = this.V;
        if (!tc9Var.I.isEmpty() && (y97Var = tc9Var.K) != null) {
            return bm.M(8.0f) + y97Var.getMeasuredHeight();
        }
        return 0;
    }
}
