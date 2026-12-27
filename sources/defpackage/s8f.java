package defpackage;

import android.content.Context;
public final class s8f implements ev2, kz3 {
    public s8f(Context context) {
    }

    @Override
    public final jf0 a(Context context, String str, jz3 jz3Var) {
        jf0 jf0Var = new jf0();
        int a = jz3Var.a(context, str, true);
        jf0Var.b = a;
        if (a != 0) {
            jf0Var.c = 1;
            return jf0Var;
        }
        int b = jz3Var.b(context, str);
        jf0Var.a = b;
        if (b != 0) {
            jf0Var.c = -1;
        }
        return jf0Var;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        return new lc4(jq2Var.c(du7.class));
    }
}
