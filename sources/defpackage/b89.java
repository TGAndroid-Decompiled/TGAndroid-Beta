package defpackage;

import android.content.Context;
public final class b89 extends rm4 {
    public final g89 V;

    public b89(g89 g89Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.V = g89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        u67 u67Var;
        g89 g89Var = this.V;
        if (!g89Var.I.isEmpty() && (u67Var = g89Var.K) != null) {
            return gl.M(8.0f) + u67Var.getMeasuredHeight();
        }
        return 0;
    }
}
