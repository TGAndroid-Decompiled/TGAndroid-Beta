package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class kka extends ev1 {
    public final tla f;

    public kka(tla tlaVar, Context context, fo5 fo5Var, Bundle bundle) {
        super(context, fo5Var, bundle);
        this.f = tlaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
