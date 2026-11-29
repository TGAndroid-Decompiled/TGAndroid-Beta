package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class va4 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        wa4 wa4Var;
        ya4 ya4Var = (ya4) view;
        ya4Var.P = z;
        if (sccVar instanceof wa4) {
            wa4Var = (wa4) sccVar;
        } else {
            wa4Var = null;
        }
        ya4Var.setHost(wa4Var);
        ya4Var.o(false, 0.0f);
        ya4Var.setScrimHidden(false);
        ya4Var.m((s67) ebcVar.H, (ArrayList) ebcVar.I);
        ya4Var.invalidate();
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.H == ebcVar2.H && Objects.equals(ebcVar.I, ebcVar2.I) && ebcVar.j == ebcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ya4(i, wqbVar, context);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d && ebcVar.C == ebcVar2.C) {
            return true;
        }
        return false;
    }
}
