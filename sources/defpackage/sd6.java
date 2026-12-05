package defpackage;

import android.content.Context;
import android.view.View;
public final class sd6 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((td6) view).set((yd6) rfcVar.H);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        td6 td6Var = new td6(i, context, false);
        td6Var.setLayoutParams(new ge9(-2, -2));
        return td6Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.H == rfcVar2.H) {
            return true;
        }
        return false;
    }
}
