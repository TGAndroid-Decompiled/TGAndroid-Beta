package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class rd4 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ud4 ud4Var;
        yd4 yd4Var = (yd4) view;
        yd4Var.f0 = z;
        if (l8fVar instanceof ud4) {
            ud4Var = (ud4) l8fVar;
        } else {
            ud4Var = null;
        }
        yd4Var.setHost(ud4Var);
        if (yd4Var.N0 != 0.0f) {
            yd4Var.N0 = 0.0f;
            yd4Var.invalidate();
        }
        yd4Var.setScrimHidden(false);
        yd4Var.x((dc7) v6fVar.H, (ArrayList) v6fVar.I);
        yd4Var.invalidate();
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.H == v6fVar2.H && Objects.equals(v6fVar.I, v6fVar2.I) && v6fVar.j == v6fVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new yd4(i, uleVar, context);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.d == v6fVar2.d && v6fVar.C == v6fVar2.C) {
            return true;
        }
        return false;
    }
}
