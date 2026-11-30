package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class gla extends kv1 {
    public final yma f;

    public gla(yma ymaVar, Context context, zm5 zm5Var, Bundle bundle) {
        super(context, zm5Var, bundle);
        this.f = ymaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
