package defpackage;

import android.content.Context;
public final class ek9 extends nt4 {
    public final jk9 b0;

    public ek9(jk9 jk9Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.b0 = jk9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        mg7 mg7Var;
        jk9 jk9Var = this.b0;
        if (!jk9Var.L.isEmpty() && (mg7Var = jk9Var.N) != null) {
            return cn.M(8.0f) + mg7Var.getMeasuredHeight();
        }
        return 0;
    }
}
