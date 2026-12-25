package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nk1 extends tn9 {
    public final Activity c;
    public final z6c d;
    public final int e;
    public final pk1 f;

    public nk1(pk1 pk1Var, Activity activity, z6c z6cVar, int i) {
        this.f = pk1Var;
        this.c = activity;
        this.d = z6cVar;
        this.e = i;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        tp7 tp7Var = cq7.w1(this.e).K3;
        if (tp7Var == null) {
            return 0;
        }
        return tp7Var.c.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        ok1 ok1Var = (ok1) vo9Var.a;
        f8c.h(d7c.X5, this.d, ok1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ok1Var.s = z;
        ok1Var.w.g(z, true);
        ok1Var.invalidate();
        tp7 tp7Var = cq7.w1(this.e).K3;
        if (tp7Var != null) {
            ArrayList arrayList = tp7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ok1Var.a((sp7) arrayList.get(i));
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new ok1(this.f, this.c));
    }
}
