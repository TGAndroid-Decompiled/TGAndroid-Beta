package defpackage;

import android.content.Context;
import android.view.View;
public final class agb extends c3f {
    public static final int c = 0;
    public ts2 b;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void a(kf9 kf9Var, View view, d3f d3fVar) {
        boolean z;
        xqa xqaVar = (xqa) view;
        if (d3fVar != null && d3fVar.h) {
            z = true;
        } else {
            z = false;
        }
        xqaVar.l(z, false);
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xqa xqaVar = (xqa) view;
        xqaVar.k(d3fVar.w, (xa7) d3fVar.H, false);
        xqaVar.j(d3fVar.e, false);
        xqaVar.l(d3fVar.h, false);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        if (this.b == null) {
            this.b = new ts2(context, wieVar);
        }
        xqa xqaVar = new xqa(context, this.b, i);
        xqaVar.A0 = true;
        xqaVar.h0 = true;
        return xqaVar;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.r == d3fVar2.r && d3fVar.e == d3fVar2.e && d3fVar.C == d3fVar2.C) {
            return true;
        }
        return false;
    }
}
