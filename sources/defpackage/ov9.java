package defpackage;

import android.content.Context;
import android.view.View;
public final class ov9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        pv9 pv9Var = (pv9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        pv9Var.a = mm0Var;
        pv9Var.w = (ix9) zqcVar.I;
        pv9Var.x = on6.a0;
        pv9Var.c(mm0Var);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new pv9(context, f6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
