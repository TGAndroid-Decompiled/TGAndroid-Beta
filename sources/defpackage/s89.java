package defpackage;

import android.content.Context;
public final class s89 extends kn4 {
    public final x89 V;

    public s89(x89 x89Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.V = x89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        n77 n77Var;
        x89 x89Var = this.V;
        if (!x89Var.I.isEmpty() && (n77Var = x89Var.K) != null) {
            return ol.M(8.0f) + n77Var.getMeasuredHeight();
        }
        return 0;
    }
}
