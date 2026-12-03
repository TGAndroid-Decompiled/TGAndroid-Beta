package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class cna extends kw1 {
    public final uoa f;

    public cna(uoa uoaVar, Context context, so5 so5Var, Bundle bundle) {
        super(context, so5Var, bundle);
        this.f = uoaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
