package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class a0b extends ay1 {
    public final s1b f;

    public a0b(s1b s1bVar, Context context, yw5 yw5Var, Bundle bundle) {
        super(context, yw5Var, bundle);
        this.f = s1bVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
