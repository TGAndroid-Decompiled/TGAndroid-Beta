package defpackage;

import android.content.Context;
public final class ood implements et2, vv3 {
    @Override
    public final Object H(mo2 mo2Var) {
        return new p84(mo2Var.e(en7.class));
    }

    @Override
    public final ae0 a(Context context, String str, uv3 uv3Var) {
        ae0 ae0Var = new ae0();
        int a = uv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = uv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
