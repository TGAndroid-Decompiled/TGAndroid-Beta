package defpackage;

import android.view.View;
import java.io.Serializable;
public final class h7f implements ka4, wjf, xjf {
    public final z7f a;

    public h7f(z7f z7fVar) {
        this.a = z7fVar;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.a.e();
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        z7f z7fVar = this.a;
        boolean z = false;
        if (!z7fVar.N.n3 && !z7fVar.y.n3) {
            Object obj = affVar.H;
            if (obj instanceof fyb) {
                z = z7fVar.l((fyb) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        z7f z7fVar = this.a;
        if (z7fVar.n) {
            rjf rjfVar = z7fVar.m0;
            if (rjfVar != null) {
                rjfVar.a(Long.valueOf(affVar.C), Boolean.FALSE);
            }
        } else if (affVar.C == -2) {
            Runnable runnable = z7fVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            rjf rjfVar2 = z7fVar.k0;
            if (rjfVar2 != null) {
                rjfVar2.a(Integer.valueOf(affVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
