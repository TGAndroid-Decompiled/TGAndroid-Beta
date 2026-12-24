package defpackage;

import android.content.Context;
public final class ke9 extends po4 {
    public final pe9 V;

    public ke9(pe9 pe9Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.V = pe9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        ab7 ab7Var;
        pe9 pe9Var = this.V;
        if (!pe9Var.I.isEmpty() && (ab7Var = pe9Var.K) != null) {
            return bm.M(8.0f) + ab7Var.getMeasuredHeight();
        }
        return 0;
    }
}
