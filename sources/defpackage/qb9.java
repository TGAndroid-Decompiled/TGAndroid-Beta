package defpackage;

import android.content.Context;
public final class qb9 extends bo4 {
    public final vb9 V;

    public qb9(vb9 vb9Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.V = vb9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        j97 j97Var;
        vb9 vb9Var = this.V;
        if (!vb9Var.I.isEmpty() && (j97Var = vb9Var.K) != null) {
            return bm.M(8.0f) + j97Var.getMeasuredHeight();
        }
        return 0;
    }
}
