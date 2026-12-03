package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class bc4 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        dc4 dc4Var;
        gc4 gc4Var = (gc4) view;
        gc4Var.R = z;
        if (pfcVar instanceof dc4) {
            dc4Var = (dc4) pfcVar;
        } else {
            dc4Var = null;
        }
        gc4Var.setHost(dc4Var);
        if (gc4Var.k0 != 0.0f) {
            gc4Var.k0 = 0.0f;
            gc4Var.invalidate();
        }
        gc4Var.setScrimHidden(false);
        gc4Var.r((s87) becVar.H, (ArrayList) becVar.I);
        gc4Var.invalidate();
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.H == becVar2.H && Objects.equals(becVar.I, becVar2.I) && becVar.j == becVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new gc4(i, rtbVar, context);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d && becVar.C == becVar2.C) {
            return true;
        }
        return false;
    }
}
