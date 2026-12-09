package defpackage;

import android.content.Context;
import android.view.View;
public final class jq2 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        long j = sgcVar.C;
        ((kq2) view).a((int) j, (int) (j >>> 32), sgcVar.k, sgcVar.m, sgcVar.o, sgcVar.r);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new kq2(iwbVar, context, false);
    }
}
