package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class rsa extends iw1 {
    public final kua f;

    public rsa(kua kuaVar, Context context, tr5 tr5Var, Bundle bundle) {
        super(context, tr5Var, bundle);
        this.f = kuaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.b0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
