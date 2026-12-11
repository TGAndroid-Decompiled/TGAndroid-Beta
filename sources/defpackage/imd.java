package defpackage;

import android.content.Context;
public final class imd implements ss2, ev3 {
    @Override
    public final zd0 a(Context context, String str, dv3 dv3Var) {
        zd0 zd0Var = new zd0();
        int a = dv3Var.a(context, str, true);
        zd0Var.b = a;
        if (a != 0) {
            zd0Var.c = 1;
            return zd0Var;
        }
        int b = dv3Var.b(context, str);
        zd0Var.a = b;
        if (b != 0) {
            zd0Var.c = -1;
        }
        return zd0Var;
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        return new y74(ao2Var.c(bm7.class));
    }
}
