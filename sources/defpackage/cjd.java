package defpackage;

import android.content.Context;
public final class cjd implements wr2, du3 {
    @Override
    public final Object X(dn2 dn2Var) {
        return new x64(dn2Var.c(xj7.class));
    }

    @Override
    public final bd0 a(Context context, String str, cu3 cu3Var) {
        bd0 bd0Var = new bd0();
        int a = cu3Var.a(context, str, true);
        bd0Var.b = a;
        if (a != 0) {
            bd0Var.c = 1;
            return bd0Var;
        }
        int b = cu3Var.b(context, str);
        bd0Var.a = b;
        if (b != 0) {
            bd0Var.c = -1;
        }
        return bd0Var;
    }
}
