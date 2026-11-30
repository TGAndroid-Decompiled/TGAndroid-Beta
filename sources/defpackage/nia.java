package defpackage;

import android.content.Context;
import android.view.View;
public final class nia extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    public static acc i(lq6 lq6Var, ogc ogcVar) {
        acc K = acc.K(nia.class);
        K.H = lq6Var;
        K.I = ogcVar;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        oia oiaVar = (oia) view;
        Object obj = accVar.H;
        if (obj instanceof a77) {
            oiaVar.f((a77) obj, z);
        } else if (obj instanceof lq6) {
            lq6 lq6Var = (lq6) obj;
            oiaVar.setTag(lq6Var);
            oiaVar.f(lq6Var.e, z);
        }
        Object obj2 = accVar.I;
        if (obj2 instanceof ogc) {
            oiaVar.setNeedPlayMessageListener((ogc) obj2);
        }
        oiaVar.e(accVar.e, false);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d && accVar.H == accVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        oia oiaVar = new oia(0, trbVar, context);
        oiaVar.setCheckForButtonPress(true);
        return oiaVar;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d && accVar.H == accVar2.H) {
            return true;
        }
        return false;
    }
}
