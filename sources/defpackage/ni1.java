package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ni1 extends lc9 {
    public final Activity c;
    public final stb d;
    public final int e;
    public final pi1 f;

    public ni1(pi1 pi1Var, Activity activity, stb stbVar, int i) {
        this.f = pi1Var;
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
        rg7 rg7Var = ah7.s1(this.e).H3;
        if (rg7Var == null) {
            return 0;
        }
        return rg7Var.c.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        oi1 oi1Var = (oi1) pd9Var.a;
        uub.h(wtb.d6, this.d, oi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        oi1Var.s = z;
        oi1Var.w.f(z, true);
        oi1Var.invalidate();
        rg7 rg7Var = ah7.s1(this.e).H3;
        if (rg7Var != null) {
            ArrayList arrayList = rg7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                oi1Var.a((qg7) arrayList.get(i));
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new oi1(this.f, this.c));
    }
}
