package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class nj4 extends lc9 {
    public final uj4 c;

    public nj4(uj4 uj4Var) {
        this.c = uj4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        uj4 uj4Var = this.c;
        ArrayList arrayList = uj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!uj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        if (pd9Var.f == 0) {
            mh3 mh3Var = (mh3) pd9Var.a;
            uj4 uj4Var = this.c;
            t87 t87Var = (t87) uj4Var.f.get(i);
            mh3Var.P = uj4Var.q0;
            mh3Var.f0(t87.B0(t87Var.k), t87Var, t87Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mh3Var.t2 = z;
            if (mh3Var.getMessage() != null && mh3Var.getMessage().e1() == t87Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, t87Var, z2, (byte) 1));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new h95(viewGroup.getContext(), null);
                r2.setText(pf6.M0(2131745471, null));
                return ny6.h(r2, r2, -1, -2);
            }
            ?? ln4Var = new ln4(viewGroup.getContext(), null);
            ln4Var.setIsSingleCell(true);
            ln4Var.setViewType(1);
            kn3Var = ln4Var;
        } else {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = kn3Var;
        return ny6.h(r2, r2, -1, -2);
    }
}
