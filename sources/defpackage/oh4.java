package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class oh4 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        rh4 rh4Var;
        vh4 vh4Var = (vh4) view;
        vh4Var.f0 = z;
        if (ptcVar instanceof rh4) {
            rh4Var = (rh4) ptcVar;
        } else {
            rh4Var = null;
        }
        vh4Var.setHost(rh4Var);
        if (vh4Var.N0 != 0.0f) {
            vh4Var.N0 = 0.0f;
            vh4Var.invalidate();
        }
        vh4Var.setScrimHidden(false);
        vh4Var.x((qh7) yrcVar.H, (ArrayList) yrcVar.I);
        vh4Var.invalidate();
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.H == yrcVar2.H && Objects.equals(yrcVar.I, yrcVar2.I) && yrcVar.j == yrcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new vh4(i, z6cVar, context);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d && yrcVar.C == yrcVar2.C) {
            return true;
        }
        return false;
    }
}
