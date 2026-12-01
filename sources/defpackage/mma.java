package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class mma extends wv1 {
    public final foa f;

    public mma(foa foaVar, Context context, wn5 wn5Var, Bundle bundle) {
        super(context, wn5Var, bundle);
        this.f = foaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
