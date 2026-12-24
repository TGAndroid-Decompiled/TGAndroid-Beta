package defpackage;

import android.content.Context;
public final class el9 extends pt4 {
    public final jl9 b0;

    public el9(jl9 jl9Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.b0 = jl9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        bh7 bh7Var;
        jl9 jl9Var = this.b0;
        if (!jl9Var.L.isEmpty() && (bh7Var = jl9Var.N) != null) {
            return cn.M(8.0f) + bh7Var.getMeasuredHeight();
        }
        return 0;
    }
}
