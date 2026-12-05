package defpackage;

import android.content.Context;
import android.view.View;
public final class hia extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((iia) view).set(rfcVar.A);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.A == rfcVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new iia(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }
}
