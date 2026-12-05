package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class koa extends jw1 {
    public final bqa f;

    public koa(bqa bqaVar, Context context, zo5 zo5Var, Bundle bundle) {
        super(context, zo5Var, bundle);
        this.f = bqaVar;
    }

    @Override
    public final void b(boolean z) {
        s7 s7Var = this.f.q0;
        if (s7Var != null) {
            s7Var.setShowSearchProgress(z);
        }
    }
}
