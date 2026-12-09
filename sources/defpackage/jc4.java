package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class jc4 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        mc4 mc4Var;
        qc4 qc4Var = (qc4) view;
        qc4Var.b0 = z;
        if (gicVar instanceof mc4) {
            mc4Var = (mc4) gicVar;
        } else {
            mc4Var = null;
        }
        qc4Var.setHost(mc4Var);
        if (qc4Var.J0 != 0.0f) {
            qc4Var.J0 = 0.0f;
            qc4Var.invalidate();
        }
        qc4Var.setScrimHidden(false);
        qc4Var.x((pa7) sgcVar.H, (ArrayList) sgcVar.I);
        qc4Var.invalidate();
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.H == sgcVar2.H && Objects.equals(sgcVar.I, sgcVar2.I) && sgcVar.j == sgcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qc4(i, iwbVar, context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d && sgcVar.C == sgcVar2.C) {
            return true;
        }
        return false;
    }
}
