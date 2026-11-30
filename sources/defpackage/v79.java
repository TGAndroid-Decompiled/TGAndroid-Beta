package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class v79 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        g77 g77Var = (g77) view;
        g77Var.a((TLObject) tacVar.H, tacVar.A, true);
        g77Var.setOnClickListener(tacVar.E);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.C == tacVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        g77 g77Var = new g77(context);
        g77Var.setBackground(pqb.L0(false));
        return g77Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.C == tacVar2.C) {
            return true;
        }
        return false;
    }
}
