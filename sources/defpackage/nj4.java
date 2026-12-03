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
            nh3 nh3Var = (nh3) pd9Var.a;
            uj4 uj4Var = this.c;
            u87 u87Var = (u87) uj4Var.f.get(i);
            nh3Var.P = uj4Var.q0;
            nh3Var.f0(u87.B0(u87Var.k), u87Var, u87Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            nh3Var.t2 = z;
            if (nh3Var.getMessage() != null && nh3Var.getMessage().f1() == u87Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            nh3Var.getViewTreeObserver().addOnPreDrawListener(new b52(this, nh3Var, u87Var, z2, (byte) 1));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln3 ln3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new i95(viewGroup.getContext(), null);
                r2.setText(qf6.M0(2131745468, null));
                return x07.h(r2, r2, -1, -2);
            }
            ?? mn4Var = new mn4(viewGroup.getContext(), null);
            mn4Var.setIsSingleCell(true);
            mn4Var.setViewType(1);
            ln3Var = mn4Var;
        } else {
            ln3Var = new ln3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = ln3Var;
        return x07.h(r2, r2, -1, -2);
    }
}
