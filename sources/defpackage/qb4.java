package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class qb4 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        tb4 tb4Var;
        xb4 xb4Var = (xb4) view;
        xb4Var.f0 = z;
        if (pgfVar instanceof tb4) {
            tb4Var = (tb4) pgfVar;
        } else {
            tb4Var = null;
        }
        xb4Var.setHost(tb4Var);
        if (xb4Var.N0 != 0.0f) {
            xb4Var.N0 = 0.0f;
            xb4Var.invalidate();
        }
        xb4Var.setScrimHidden(false);
        xb4Var.x((z77) affVar.H, (ArrayList) affVar.I);
        xb4Var.invalidate();
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.H == affVar2.H && Objects.equals(affVar.I, affVar2.I) && affVar.j == affVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xb4(i, wueVar, context);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d && affVar.C == affVar2.C) {
            return true;
        }
        return false;
    }
}
