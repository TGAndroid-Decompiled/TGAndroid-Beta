package defpackage;

import android.content.Context;
import android.view.View;
public final class t7f extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        int i;
        u7f u7fVar = (u7f) view;
        boolean z3 = false;
        if (affVar.s) {
            u7fVar.f();
        } else {
            Object obj = affVar.H;
            if (obj == null) {
                if (affVar.d == -2) {
                    u7fVar.c();
                } else {
                    if ((affVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u7fVar.d(z2, affVar.r, affVar.e);
                }
            } else if (obj instanceof fyb) {
                boolean z4 = affVar.J;
                long j = affVar.y;
                if (!z4) {
                    u7fVar.g(j, (fyb) obj, affVar.e);
                } else {
                    u7fVar.b(j, (fyb) obj, affVar.e);
                }
            }
        }
        if (o3h.a(affVar.z, 8)) {
            i = pm.M(10.0f);
        } else {
            i = 0;
        }
        u7fVar.P = i;
        if (pgfVar != null && pgfVar.n3 && u7fVar.s) {
            z3 = true;
        }
        u7fVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new u7f(i, wueVar, context);
    }
}
