package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class sd9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yb7 yb7Var = (yb7) view;
        yb7Var.a((TLObject) sgcVar.H, sgcVar.A, true);
        yb7Var.setOnClickListener(sgcVar.E);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.C == sgcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yb7 yb7Var = new yb7(context);
        yb7Var.setBackground(nwb.M0(false));
        return yb7Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.C == sgcVar2.C) {
            return true;
        }
        return false;
    }
}
