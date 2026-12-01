package defpackage;

import android.content.Context;
import android.view.View;
public final class mh9 extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(String str) {
        cdc K = cdc.K(mh9.class);
        K.m = str;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((nh9) view).set(cdcVar.m);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new nh9(context, vsbVar);
    }
}
