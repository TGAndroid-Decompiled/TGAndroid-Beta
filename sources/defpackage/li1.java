package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class li1 extends t99 {
    public final Activity c;
    public final wqb d;
    public final int e;
    public final ni1 f;

    public li1(ni1 ni1Var, Activity activity, wqb wqbVar, int i) {
        this.f = ni1Var;
        this.c = activity;
        this.d = wqbVar;
        this.e = i;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        pe7 pe7Var = ye7.t1(this.e).F3;
        if (pe7Var == null) {
            return 0;
        }
        return pe7Var.c.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        mi1 mi1Var = (mi1) xa9Var.a;
        asb.h(brb.d6, this.d, mi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        mi1Var.s = z;
        mi1Var.w.f(z, true);
        mi1Var.invalidate();
        pe7 pe7Var = ye7.t1(this.e).F3;
        if (pe7Var != null) {
            ArrayList arrayList = pe7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                mi1Var.a((oe7) arrayList.get(i));
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new mi1(this.f, this.c));
    }
}
