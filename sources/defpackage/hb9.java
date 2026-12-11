package defpackage;

import android.content.Context;
public final class hb9 extends ao4 {
    public final mb9 V;

    public hb9(mb9 mb9Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.V = mb9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        x87 x87Var;
        mb9 mb9Var = this.V;
        if (!mb9Var.I.isEmpty() && (x87Var = mb9Var.K) != null) {
            return am.M(8.0f) + x87Var.getMeasuredHeight();
        }
        return 0;
    }
}
