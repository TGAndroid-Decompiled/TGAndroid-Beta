package defpackage;

import android.content.Context;
public final class bkd implements js2, wu3 {
    @Override
    public final Object X(rn2 rn2Var) {
        return new r74(rn2Var.e(qk7.class));
    }

    @Override
    public final od0 a(Context context, String str, vu3 vu3Var) {
        od0 od0Var = new od0();
        int a = vu3Var.a(context, str, true);
        od0Var.b = a;
        if (a != 0) {
            od0Var.c = 1;
            return od0Var;
        }
        int b = vu3Var.b(context, str);
        od0Var.a = b;
        if (b != 0) {
            od0Var.c = -1;
        }
        return od0Var;
    }
}
