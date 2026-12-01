package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class hb4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        jb4 jb4Var;
        mb4 mb4Var = (mb4) view;
        mb4Var.Q = z;
        if (qecVar instanceof jb4) {
            jb4Var = (jb4) qecVar;
        } else {
            jb4Var = null;
        }
        mb4Var.setHost(jb4Var);
        if (mb4Var.h0 != 0.0f) {
            mb4Var.h0 = 0.0f;
            mb4Var.invalidate();
        }
        mb4Var.setScrimHidden(false);
        mb4Var.o((z77) cdcVar.H, (ArrayList) cdcVar.I);
        mb4Var.invalidate();
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.H == cdcVar2.H && Objects.equals(cdcVar.I, cdcVar2.I) && cdcVar.j == cdcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new mb4(i, vsbVar, context);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d && cdcVar.C == cdcVar2.C) {
            return true;
        }
        return false;
    }
}
