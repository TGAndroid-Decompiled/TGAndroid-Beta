package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class vc4 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        yc4 yc4Var;
        cd4 cd4Var = (cd4) view;
        cd4Var.c0 = z;
        if (pmcVar instanceof yc4) {
            yc4Var = (yc4) pmcVar;
        } else {
            yc4Var = null;
        }
        cd4Var.setHost(yc4Var);
        if (cd4Var.K0 != 0.0f) {
            cd4Var.K0 = 0.0f;
            cd4Var.invalidate();
        }
        cd4Var.setScrimHidden(false);
        cd4Var.x((fc7) ykcVar.H, (ArrayList) ykcVar.I);
        cd4Var.invalidate();
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.H == ykcVar2.H && Objects.equals(ykcVar.I, ykcVar2.I) && ykcVar.j == ykcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new cd4(i, k0cVar, context);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d && ykcVar.C == ykcVar2.C) {
            return true;
        }
        return false;
    }
}
