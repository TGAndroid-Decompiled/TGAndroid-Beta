package defpackage;

import android.content.Context;
public final class bkd implements ks2, xu3 {
    @Override
    public final Object X(sn2 sn2Var) {
        return new s74(sn2Var.e(rk7.class));
    }

    @Override
    public final pd0 a(Context context, String str, wu3 wu3Var) {
        pd0 pd0Var = new pd0();
        int a = wu3Var.a(context, str, true);
        pd0Var.b = a;
        if (a != 0) {
            pd0Var.c = 1;
            return pd0Var;
        }
        int b = wu3Var.b(context, str);
        pd0Var.a = b;
        if (b != 0) {
            pd0Var.c = -1;
        }
        return pd0Var;
    }
}
