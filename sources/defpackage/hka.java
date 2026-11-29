package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class hka extends hw1 {
    public final zla f;

    public hka(zla zlaVar, Context context, qm5 qm5Var, Bundle bundle) {
        super(context, qm5Var, bundle);
        this.f = zlaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
