package defpackage;

import android.content.Context;
import android.view.View;
public final class ila extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        Object obj = gicVar.H;
        if (obj instanceof i19) {
            i19 i19Var = (i19) obj;
            ((kla) view).b(gicVar.m, i19Var.d, i19Var.e, z);
        } else if (obj instanceof xi7) {
            ((kla) view).a(gicVar.m, ((xi7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new kla(context);
    }
}
