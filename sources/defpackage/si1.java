package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class si1 extends be9 {
    public final Activity c;
    public final nvb d;
    public final int e;
    public final ui1 f;

    public si1(ui1 ui1Var, Activity activity, nvb nvbVar, int i) {
        this.f = ui1Var;
        this.c = activity;
        this.d = nvbVar;
        this.e = i;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        hh7 hh7Var = qh7.s1(this.e).H3;
        if (hh7Var == null) {
            return 0;
        }
        return hh7Var.c.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        ti1 ti1Var = (ti1) ef9Var.a;
        qwb.h(svb.d6, this.d, ti1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ti1Var.s = z;
        ti1Var.w.f(z, true);
        ti1Var.invalidate();
        hh7 hh7Var = qh7.s1(this.e).H3;
        if (hh7Var != null) {
            ArrayList arrayList = hh7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ti1Var.a((gh7) arrayList.get(i));
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new ti1(this.f, this.c));
    }
}
