package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(CharSequence charSequence, String str) {
        gic M = gic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new k32(context, yxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
