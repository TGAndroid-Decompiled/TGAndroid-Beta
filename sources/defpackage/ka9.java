package defpackage;

import android.content.Context;
public final class ka9 extends wn4 {
    public final pa9 V;

    public ka9(pa9 pa9Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.V = pa9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        f87 f87Var;
        pa9 pa9Var = this.V;
        if (!pa9Var.I.isEmpty() && (f87Var = pa9Var.K) != null) {
            return ul.M(8.0f) + f87Var.getMeasuredHeight();
        }
        return 0;
    }
}
