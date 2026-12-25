package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class iza extends fy1 {
    public final a1b f;

    public iza(a1b a1bVar, Context context, dx5 dx5Var, Bundle bundle) {
        super(context, dx5Var, bundle);
        this.f = a1bVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
