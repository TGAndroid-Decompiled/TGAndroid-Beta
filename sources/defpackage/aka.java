package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class aka extends kv1 {
    public final sla f;

    public aka(sla slaVar, Context context, vl5 vl5Var, Bundle bundle) {
        super(context, vl5Var, bundle);
        this.f = slaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
