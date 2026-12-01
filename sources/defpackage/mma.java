package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class mma extends wv1 {
    public final eoa f;

    public mma(eoa eoaVar, Context context, xn5 xn5Var, Bundle bundle) {
        super(context, xn5Var, bundle);
        this.f = eoaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
