package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class rya extends ix1 {
    public final m0b f;

    public rya(m0b m0bVar, Context context, aw5 aw5Var, Bundle bundle) {
        super(context, aw5Var, bundle);
        this.f = m0bVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
