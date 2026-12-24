package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class i0b extends hy1 {
    public final a2b f;

    public i0b(a2b a2bVar, Context context, hx5 hx5Var, Bundle bundle) {
        super(context, hx5Var, bundle);
        this.f = a2bVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
