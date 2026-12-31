package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class da9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        f97 f97Var = (f97) view;
        f97Var.a((TLObject) affVar.H, affVar.A, true);
        f97Var.setOnClickListener(affVar.E);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.C == affVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        f97 f97Var = new f97(context);
        f97Var.setBackground(ave.L0(false));
        return f97Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.C == affVar2.C) {
            return true;
        }
        return false;
    }
}
