package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class ma4 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        oa4 oa4Var;
        ra4 ra4Var = (ra4) view;
        ra4Var.Q = z;
        if (odcVar instanceof oa4) {
            oa4Var = (oa4) odcVar;
        } else {
            oa4Var = null;
        }
        ra4Var.setHost(oa4Var);
        if (ra4Var.h0 != 0.0f) {
            ra4Var.h0 = 0.0f;
            ra4Var.invalidate();
        }
        ra4Var.setScrimHidden(false);
        ra4Var.o((a77) accVar.H, (ArrayList) accVar.I);
        ra4Var.invalidate();
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.H == accVar2.H && Objects.equals(accVar.I, accVar2.I) && accVar.j == accVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ra4(i, trbVar, context);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d && accVar.C == accVar2.C) {
            return true;
        }
        return false;
    }
}
