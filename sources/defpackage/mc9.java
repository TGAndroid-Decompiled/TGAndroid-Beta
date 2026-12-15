package defpackage;

import android.content.Context;
public final class mc9 extends ro4 {
    public final rc9 V;

    public mc9(rc9 rc9Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.V = rc9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        w97 w97Var;
        rc9 rc9Var = this.V;
        if (!rc9Var.I.isEmpty() && (w97Var = rc9Var.K) != null) {
            return bm.M(8.0f) + w97Var.getMeasuredHeight();
        }
        return 0;
    }
}
