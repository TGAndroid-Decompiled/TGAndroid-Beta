package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class ga4 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ia4 ia4Var;
        la4 la4Var = (la4) view;
        la4Var.Q = z;
        if (hccVar instanceof ia4) {
            ia4Var = (ia4) hccVar;
        } else {
            ia4Var = null;
        }
        la4Var.setHost(ia4Var);
        if (la4Var.h0 != 0.0f) {
            la4Var.h0 = 0.0f;
            la4Var.invalidate();
        }
        la4Var.setScrimHidden(false);
        la4Var.p((y57) tacVar.H, (ArrayList) tacVar.I);
        la4Var.invalidate();
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.H == tacVar2.H && Objects.equals(tacVar.I, tacVar2.I) && tacVar.j == tacVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new la4(i, kqbVar, context);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d && tacVar.C == tacVar2.C) {
            return true;
        }
        return false;
    }
}
