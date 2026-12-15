package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class tqa extends pw1 {
    public final nsa f;

    public tqa(nsa nsaVar, Context context, dr5 dr5Var, Bundle bundle) {
        super(context, dr5Var, bundle);
        this.f = nsaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
