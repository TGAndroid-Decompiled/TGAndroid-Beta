package defpackage;

import android.content.Context;
public final class hgd implements cr2, et3 {
    @Override
    public final rc0 a(Context context, String str, dt3 dt3Var) {
        rc0 rc0Var = new rc0();
        int a = dt3Var.a(context, str, true);
        rc0Var.b = a;
        if (a != 0) {
            rc0Var.c = 1;
            return rc0Var;
        }
        int b = dt3Var.b(context, str);
        rc0Var.a = b;
        if (b != 0) {
            rc0Var.c = -1;
        }
        return rc0Var;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        return new z54(jm2Var.d(th7.class));
    }
}
