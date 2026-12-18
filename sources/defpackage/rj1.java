package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rj1 extends an9 {
    public final Activity c;
    public final f6c d;
    public final int e;
    public final tj1 f;

    public rj1(tj1 tj1Var, Activity activity, f6c f6cVar, int i) {
        this.f = tj1Var;
        this.c = activity;
        this.d = f6cVar;
        this.e = i;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        vo7 vo7Var = ep7.s1(this.e).K3;
        if (vo7Var == null) {
            return 0;
        }
        return vo7Var.c.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        sj1 sj1Var = (sj1) co9Var.a;
        m7c.h(j6c.X5, this.d, sj1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        sj1Var.s = z;
        sj1Var.w.f(z, true);
        sj1Var.invalidate();
        vo7 vo7Var = ep7.s1(this.e).K3;
        if (vo7Var != null) {
            ArrayList arrayList = vo7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                sj1Var.a((uo7) arrayList.get(i));
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new sj1(this.f, this.c));
    }
}
