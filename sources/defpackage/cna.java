package defpackage;

import android.content.Context;
import android.view.View;
public final class cna extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    public static d3f i(mu6 mu6Var, e8f e8fVar) {
        d3f M = d3f.M(cna.class);
        M.H = mu6Var;
        M.I = e8fVar;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dna dnaVar = (dna) view;
        Object obj = d3fVar.H;
        if (obj instanceof xa7) {
            dnaVar.f((xa7) obj, z);
        } else if (obj instanceof mu6) {
            mu6 mu6Var = (mu6) obj;
            dnaVar.setTag(mu6Var);
            dnaVar.f(mu6Var.e, z);
        }
        Object obj2 = d3fVar.I;
        if (obj2 instanceof e8f) {
            dnaVar.setNeedPlayMessageListener((e8f) obj2);
        }
        dnaVar.e(d3fVar.e, false);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d && d3fVar.H == d3fVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dna dnaVar = new dna(0, wieVar, context);
        dnaVar.setCheckForButtonPress(true);
        return dnaVar;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d && d3fVar.H == d3fVar2.H) {
            return true;
        }
        return false;
    }
}
