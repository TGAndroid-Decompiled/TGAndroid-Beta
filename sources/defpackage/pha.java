package defpackage;

import android.content.Context;
import android.view.View;
public final class pha extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        Object obj = cecVar.H;
        if (obj instanceof ox8) {
            ox8 ox8Var = (ox8) obj;
            ((rha) view).b(cecVar.m, ox8Var.d, ox8Var.e, z);
        } else if (obj instanceof mg7) {
            ((rha) view).a(cecVar.m, ((mg7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new rha(context);
    }
}
