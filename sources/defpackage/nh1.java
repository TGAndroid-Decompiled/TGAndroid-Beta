package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nh1 extends k99 {
    public final Activity c;
    public final kqb d;
    public final int e;
    public final ph1 f;

    public nh1(ph1 ph1Var, Activity activity, kqb kqbVar, int i) {
        this.f = ph1Var;
        this.c = activity;
        this.d = kqbVar;
        this.e = i;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        td7 td7Var = ce7.s1(this.e).F3;
        if (td7Var == null) {
            return 0;
        }
        return td7Var.c.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        oh1 oh1Var = (oh1) na9Var.a;
        nrb.h(pqb.d6, this.d, oh1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        oh1Var.s = z;
        oh1Var.w.f(z, true);
        oh1Var.invalidate();
        td7 td7Var = ce7.s1(this.e).F3;
        if (td7Var != null) {
            ArrayList arrayList = td7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                oh1Var.a((sd7) arrayList.get(i));
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new oh1(this.f, this.c));
    }
}
