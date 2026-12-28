package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class qd4 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        td4 td4Var;
        xd4 xd4Var = (xd4) view;
        xd4Var.f0 = z;
        if (t4fVar instanceof td4) {
            td4Var = (td4) t4fVar;
        } else {
            td4Var = null;
        }
        xd4Var.setHost(td4Var);
        if (xd4Var.N0 != 0.0f) {
            xd4Var.N0 = 0.0f;
            xd4Var.invalidate();
        }
        xd4Var.setScrimHidden(false);
        xd4Var.x((xa7) d3fVar.H, (ArrayList) d3fVar.I);
        xd4Var.invalidate();
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.H == d3fVar2.H && Objects.equals(d3fVar.I, d3fVar2.I) && d3fVar.j == d3fVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xd4(i, wieVar, context);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d && d3fVar.C == d3fVar2.C) {
            return true;
        }
        return false;
    }
}
