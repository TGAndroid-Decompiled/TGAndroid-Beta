package defpackage;

import android.content.Context;
import android.view.View;
public final class hd6 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((id6) view).set((nd6) cecVar.H);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        id6 id6Var = new id6(i, context, false);
        id6Var.setLayoutParams(new bd9(-2, -2));
        return id6Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.H == cecVar2.H) {
            return true;
        }
        return false;
    }
}
