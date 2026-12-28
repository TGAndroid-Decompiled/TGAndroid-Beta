package defpackage;

import android.content.Context;
public final class czf implements ps2, jw3 {
    public czf(Context context) {
    }

    @Override
    public final qe0 a(Context context, String str, iw3 iw3Var) {
        qe0 qe0Var = new qe0();
        int a = iw3Var.a(context, str, true);
        qe0Var.b = a;
        if (a != 0) {
            qe0Var.c = 1;
            return qe0Var;
        }
        int b = iw3Var.b(context, str);
        qe0Var.a = b;
        if (b != 0) {
            qe0Var.c = -1;
        }
        return qe0Var;
    }

    @Override
    public final Object r0(un2 un2Var) {
        return new w84(un2Var.e(an7.class));
    }
}
