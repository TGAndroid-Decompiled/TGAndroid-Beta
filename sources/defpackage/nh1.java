package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nh1 extends qa9 {
    public final Activity c;
    public final trb d;
    public final int e;
    public final ph1 f;

    public nh1(ph1 ph1Var, Activity activity, trb trbVar, int i) {
        this.f = ph1Var;
        this.c = activity;
        this.d = trbVar;
        this.e = i;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        ve7 ve7Var = ef7.s1(this.e).F3;
        if (ve7Var == null) {
            return 0;
        }
        return ve7Var.c.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        oh1 oh1Var = (oh1) ub9Var.a;
        vsb.h(xrb.d6, this.d, oh1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        oh1Var.s = z;
        oh1Var.w.f(z, true);
        oh1Var.invalidate();
        ve7 ve7Var = ef7.s1(this.e).F3;
        if (ve7Var != null) {
            ArrayList arrayList = ve7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                oh1Var.a((ue7) arrayList.get(i));
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new oh1(this.f, this.c));
    }
}
