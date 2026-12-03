package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class cc4 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ec4 ec4Var;
        hc4 hc4Var = (hc4) view;
        hc4Var.R = z;
        if (qfcVar instanceof ec4) {
            ec4Var = (ec4) qfcVar;
        } else {
            ec4Var = null;
        }
        hc4Var.setHost(ec4Var);
        if (hc4Var.k0 != 0.0f) {
            hc4Var.k0 = 0.0f;
            hc4Var.invalidate();
        }
        hc4Var.setScrimHidden(false);
        hc4Var.r((u87) cecVar.H, (ArrayList) cecVar.I);
        hc4Var.invalidate();
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.H == cecVar2.H && Objects.equals(cecVar.I, cecVar2.I) && cecVar.j == cecVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new hc4(i, stbVar, context);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d && cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }
}
