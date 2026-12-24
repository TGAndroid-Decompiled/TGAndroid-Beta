package defpackage;

import android.content.Context;
public final class npd implements mv2, qz3 {
    public npd(Context context) {
    }

    @Override
    public final lf0 a(Context context, String str, pz3 pz3Var) {
        lf0 lf0Var = new lf0();
        int a = pz3Var.a(context, str, true);
        lf0Var.b = a;
        if (a != 0) {
            lf0Var.c = 1;
            return lf0Var;
        }
        int b = pz3Var.b(context, str);
        lf0Var.a = b;
        if (b != 0) {
            lf0Var.c = -1;
        }
        return lf0Var;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        return new sc4(rq2Var.c(hu7.class));
    }
}
