package defpackage;

import android.content.Context;
public final class bod implements et2, sv3 {
    @Override
    public final Object H(mo2 mo2Var) {
        return new m84(mo2Var.e(ym7.class));
    }

    @Override
    public final ae0 a(Context context, String str, rv3 rv3Var) {
        ae0 ae0Var = new ae0();
        int a = rv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = rv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
