package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class ba9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        i97 i97Var = (i97) view;
        i97Var.a((TLObject) cdcVar.H, cdcVar.A, true);
        i97Var.setOnClickListener(cdcVar.E);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.C == cdcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        i97 i97Var = new i97(context);
        i97Var.setBackground(zsb.L0(false));
        return i97Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.C == cdcVar2.C) {
            return true;
        }
        return false;
    }
}
