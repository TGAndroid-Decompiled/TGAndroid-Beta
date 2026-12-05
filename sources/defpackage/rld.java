package defpackage;

import android.content.Context;
public final class rld implements ks2, yu3 {
    @Override
    public final Object X(rn2 rn2Var) {
        return new r74(rn2Var.c(cl7.class));
    }

    @Override
    public final pd0 a(Context context, String str, xu3 xu3Var) {
        pd0 pd0Var = new pd0();
        int a = xu3Var.a(context, str, true);
        pd0Var.b = a;
        if (a != 0) {
            pd0Var.c = 1;
            return pd0Var;
        }
        int b = xu3Var.b(context, str);
        pd0Var.a = b;
        if (b != 0) {
            pd0Var.c = -1;
        }
        return pd0Var;
    }
}
