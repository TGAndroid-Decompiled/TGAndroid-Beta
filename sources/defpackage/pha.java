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
        if (obj instanceof px8) {
            px8 px8Var = (px8) obj;
            ((rha) view).b(cecVar.m, px8Var.d, px8Var.e, z);
        } else if (obj instanceof ng7) {
            ((rha) view).a(cecVar.m, ((ng7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new rha(context);
    }
}
