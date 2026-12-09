package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class rpa extends sw1 {
    public final kra f;

    public rpa(kra kraVar, Context context, jq5 jq5Var, Bundle bundle) {
        super(context, jq5Var, bundle);
        this.f = kraVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
