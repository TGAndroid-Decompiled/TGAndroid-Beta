package defpackage;

import android.content.Context;
public final class qd9 extends lp4 {
    public final vd9 b0;

    public qd9(vd9 vd9Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.b0 = vd9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        za7 za7Var;
        vd9 vd9Var = this.b0;
        if (!vd9Var.L.isEmpty() && (za7Var = vd9Var.N) != null) {
            return nm.M(8.0f) + za7Var.getMeasuredHeight();
        }
        return 0;
    }
}
