package defpackage;

import android.content.Context;
import android.view.View;
public final class nc6 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((oc6) view).set((tc6) fdcVar.H);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        oc6 oc6Var = new oc6(i, context, false);
        oc6Var.setLayoutParams(new kc9(-2, -2));
        return oc6Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.H == fdcVar2.H) {
            return true;
        }
        return false;
    }
}
