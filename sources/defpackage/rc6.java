package defpackage;

import android.content.Context;
import android.view.View;
public final class rc6 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((sc6) view).set((uc6) fdcVar.H);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new sc6(context);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.H == fdcVar2.H) {
            return true;
        }
        return false;
    }
}
