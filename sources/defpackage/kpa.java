package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class kpa extends pw1 {
    public final era f;

    public kpa(era eraVar, Context context, iq5 iq5Var, Bundle bundle) {
        super(context, iq5Var, bundle);
        this.f = eraVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
