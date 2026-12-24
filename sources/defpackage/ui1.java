package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ui1 extends ai9 {
    public final Activity c;
    public final k0c d;
    public final int e;
    public final wi1 f;

    public ui1(wi1 wi1Var, Activity activity, k0c k0cVar, int i) {
        this.f = wi1Var;
        this.c = activity;
        this.d = k0cVar;
        this.e = i;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        gk7 gk7Var = pk7.u1(this.e).H3;
        if (gk7Var == null) {
            return 0;
        }
        return gk7Var.c.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        vi1 vi1Var = (vi1) cj9Var.a;
        r1c.h(p0c.X5, this.d, vi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        vi1Var.s = z;
        vi1Var.w.g(z, true);
        vi1Var.invalidate();
        gk7 gk7Var = pk7.u1(this.e).H3;
        if (gk7Var != null) {
            ArrayList arrayList = gk7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                vi1Var.a((fk7) arrayList.get(i));
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new vi1(this.f, this.c));
    }
}
