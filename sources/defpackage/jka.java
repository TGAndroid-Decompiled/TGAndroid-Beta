package defpackage;

import android.content.Context;
import android.view.View;
public final class jka extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(ds6 ds6Var, ric ricVar) {
        cec L = cec.L(jka.class);
        L.H = ds6Var;
        L.I = ricVar;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        kka kkaVar = (kka) view;
        Object obj = cecVar.H;
        if (obj instanceof u87) {
            kkaVar.f((u87) obj, z);
        } else if (obj instanceof ds6) {
            ds6 ds6Var = (ds6) obj;
            kkaVar.setTag(ds6Var);
            kkaVar.f(ds6Var.e, z);
        }
        Object obj2 = cecVar.I;
        if (obj2 instanceof ric) {
            kkaVar.setNeedPlayMessageListener((ric) obj2);
        }
        kkaVar.e(cecVar.e, false);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d && cecVar.H == cecVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        kka kkaVar = new kka(0, stbVar, context);
        kkaVar.setCheckForButtonPress(true);
        return kkaVar;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d && cecVar.H == cecVar2.H) {
            return true;
        }
        return false;
    }
}
