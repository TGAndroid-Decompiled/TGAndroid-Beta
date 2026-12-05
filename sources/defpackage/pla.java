package defpackage;

import android.content.Context;
import android.view.View;
public final class pla extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    public static rfc i(ns6 ns6Var, gkc gkcVar) {
        rfc L = rfc.L(pla.class);
        L.H = ns6Var;
        L.I = gkcVar;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        qla qlaVar = (qla) view;
        Object obj = rfcVar.H;
        if (obj instanceof e97) {
            qlaVar.f((e97) obj, z);
        } else if (obj instanceof ns6) {
            ns6 ns6Var = (ns6) obj;
            qlaVar.setTag(ns6Var);
            qlaVar.f(ns6Var.e, z);
        }
        Object obj2 = rfcVar.I;
        if (obj2 instanceof gkc) {
            qlaVar.setNeedPlayMessageListener((gkc) obj2);
        }
        qlaVar.e(rfcVar.e, false);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        qla qlaVar = new qla(0, hvbVar, context);
        qlaVar.setCheckForButtonPress(true);
        return qlaVar;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H) {
            return true;
        }
        return false;
    }
}
