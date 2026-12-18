package defpackage;

import android.content.Context;
public final class kj9 extends js4 {
    public final pj9 b0;

    public kj9(pj9 pj9Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.b0 = pj9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        of7 of7Var;
        pj9 pj9Var = this.b0;
        if (!pj9Var.L.isEmpty() && (of7Var = pj9Var.N) != null) {
            return cm.M(8.0f) + of7Var.getMeasuredHeight();
        }
        return 0;
    }
}
