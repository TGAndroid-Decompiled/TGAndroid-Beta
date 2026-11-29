package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class c89 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        a87 a87Var = (a87) view;
        a87Var.a((TLObject) ebcVar.H, ebcVar.A, true);
        a87Var.setOnClickListener(ebcVar.E);
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.C == ebcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        a87 a87Var = new a87(context);
        a87Var.setBackground(brb.L0(false));
        return a87Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.C == ebcVar2.C) {
            return true;
        }
        return false;
    }
}
