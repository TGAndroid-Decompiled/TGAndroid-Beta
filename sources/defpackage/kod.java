package defpackage;

import android.content.Context;
public final class kod implements et2, uv3 {
    @Override
    public final Object H(mo2 mo2Var) {
        return new o84(mo2Var.e(bn7.class));
    }

    @Override
    public final ae0 a(Context context, String str, tv3 tv3Var) {
        ae0 ae0Var = new ae0();
        int a = tv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = tv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
