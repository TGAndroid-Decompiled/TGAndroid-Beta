package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mi1 extends kc9 {
    public final Activity c;
    public final rtb d;
    public final int e;
    public final oi1 f;

    public mi1(oi1 oi1Var, Activity activity, rtb rtbVar, int i) {
        this.f = oi1Var;
        this.c = activity;
        this.d = rtbVar;
        this.e = i;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        pg7 pg7Var = yg7.s1(this.e).F3;
        if (pg7Var == null) {
            return 0;
        }
        return pg7Var.c.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        ni1 ni1Var = (ni1) od9Var.a;
        uub.h(wtb.d6, this.d, ni1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        pg7 pg7Var = yg7.s1(this.e).F3;
        if (pg7Var != null) {
            ArrayList arrayList = pg7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ni1Var.a((og7) arrayList.get(i));
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new ni1(this.f, this.c));
    }
}
