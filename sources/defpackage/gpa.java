package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class gpa extends gw1 {
    public final uqa f;

    public gpa(uqa uqaVar, Context context, jr5 jr5Var, Bundle bundle) {
        super(context, jr5Var, bundle);
        this.f = uqaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.e0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
