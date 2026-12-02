package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mi1 extends lc9 {
    public final Activity c;
    public final stb d;
    public final int e;
    public final oi1 f;

    public mi1(oi1 oi1Var, Activity activity, stb stbVar, int i) {
        this.f = oi1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = i;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        qg7 qg7Var = zg7.s1(this.e).F3;
        if (qg7Var == null) {
            return 0;
        }
        return qg7Var.c.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        ni1 ni1Var = (ni1) pd9Var.a;
        vub.h(xtb.d6, this.d, ni1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        qg7 qg7Var = zg7.s1(this.e).F3;
        if (qg7Var != null) {
            ArrayList arrayList = qg7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ni1Var.a((pg7) arrayList.get(i));
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new ni1(this.f, this.c));
    }
}
