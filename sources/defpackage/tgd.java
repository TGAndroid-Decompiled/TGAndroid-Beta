package defpackage;

import android.content.Context;
public final class tgd implements zr2, du3 {
    @Override
    public final rd0 a(Context context, String str, cu3 cu3Var) {
        rd0 rd0Var = new rd0();
        int a = cu3Var.a(context, str, true);
        rd0Var.b = a;
        if (a != 0) {
            rd0Var.c = 1;
            return rd0Var;
        }
        int b = cu3Var.b(context, str);
        rd0Var.a = b;
        if (b != 0) {
            rd0Var.c = -1;
        }
        return rd0Var;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        return new u64(hn2Var.d(pi7.class));
    }
}
