package defpackage;

import android.content.Context;
public final class lc9 extends qo4 {
    public final qc9 V;

    public lc9(qc9 qc9Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.V = qc9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        v97 v97Var;
        qc9 qc9Var = this.V;
        if (!qc9Var.I.isEmpty() && (v97Var = qc9Var.K) != null) {
            return bm.M(8.0f) + v97Var.getMeasuredHeight();
        }
        return 0;
    }
}
