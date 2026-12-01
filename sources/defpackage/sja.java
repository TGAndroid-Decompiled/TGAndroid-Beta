package defpackage;

import android.content.Context;
import android.view.View;
public final class sja extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    public static fdc i(jr6 jr6Var, thc thcVar) {
        fdc L = fdc.L(sja.class);
        L.H = jr6Var;
        L.I = thcVar;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        tja tjaVar = (tja) view;
        Object obj = fdcVar.H;
        if (obj instanceof a87) {
            tjaVar.f((a87) obj, z);
        } else if (obj instanceof jr6) {
            jr6 jr6Var = (jr6) obj;
            tjaVar.setTag(jr6Var);
            tjaVar.f(jr6Var.e, z);
        }
        Object obj2 = fdcVar.I;
        if (obj2 instanceof thc) {
            tjaVar.setNeedPlayMessageListener((thc) obj2);
        }
        tjaVar.e(fdcVar.e, false);
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d && fdcVar.H == fdcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        tja tjaVar = new tja(0, ysbVar, context);
        tjaVar.setCheckForButtonPress(true);
        return tjaVar;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d && fdcVar.H == fdcVar2.H) {
            return true;
        }
        return false;
    }
}
