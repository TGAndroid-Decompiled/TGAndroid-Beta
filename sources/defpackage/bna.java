package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class bna extends jw1 {
    public final uoa f;

    public bna(uoa uoaVar, Context context, ro5 ro5Var, Bundle bundle) {
        super(context, ro5Var, bundle);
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
