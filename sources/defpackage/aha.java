package defpackage;

import android.content.Context;
import android.view.View;
public final class aha extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        Object obj = hdcVar.H;
        if (obj instanceof xw8) {
            xw8 xw8Var = (xw8) obj;
            ((cha) view).b(hdcVar.m, xw8Var.d, xw8Var.e, z);
        } else if (obj instanceof sf7) {
            ((cha) view).a(hdcVar.m, ((sf7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new cha(context);
    }
}
