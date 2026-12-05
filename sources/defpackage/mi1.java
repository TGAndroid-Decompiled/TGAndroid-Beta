package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mi1 extends sd9 {
    public final Activity c;
    public final hvb d;
    public final int e;
    public final oi1 f;

    public mi1(oi1 oi1Var, Activity activity, hvb hvbVar, int i) {
        this.f = oi1Var;
        this.c = activity;
        this.d = hvbVar;
        this.e = i;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        bh7 bh7Var = kh7.s1(this.e).H3;
        if (bh7Var == null) {
            return 0;
        }
        return bh7Var.c.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        ni1 ni1Var = (ni1) ue9Var.a;
        jwb.h(lvb.d6, this.d, ni1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        bh7 bh7Var = kh7.s1(this.e).H3;
        if (bh7Var != null) {
            ArrayList arrayList = bh7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ni1Var.a((ah7) arrayList.get(i));
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new ni1(this.f, this.c));
    }
}
