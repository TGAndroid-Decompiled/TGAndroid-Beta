package defpackage;

import android.content.Context;
import android.view.View;
public final class hn2 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        in2 in2Var = new in2(context, hvbVar, (byte) 0);
        in2Var.setIsSingleCell(true);
        in2Var.setViewType(35);
        return in2Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
