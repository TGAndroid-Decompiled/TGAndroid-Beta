package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class uh4 extends qa9 {
    public final ci4 c;

    public uh4(ci4 ci4Var) {
        this.c = ci4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        ci4 ci4Var = this.c;
        ArrayList arrayList = ci4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ci4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        if (ub9Var.f == 0) {
            ag3 ag3Var = (ag3) ub9Var.a;
            ci4 ci4Var = this.c;
            a77 a77Var = (a77) ci4Var.f.get(i);
            ag3Var.P = ci4Var.q0;
            ag3Var.f0(a77.B0(a77Var.k), a77Var, a77Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ag3Var.t2 = z;
            if (ag3Var.getMessage() != null && ag3Var.getMessage().e1() == a77Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ag3Var.getViewTreeObserver().addOnPreDrawListener(new x32(this, ag3Var, a77Var, z2, (byte) 1));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        zl3 zl3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new p75(viewGroup.getContext(), null);
                r2.setText(xd6.M0(2131745476, null));
                return uv6.h(r2, r2, -1, -2);
            }
            ?? ul4Var = new ul4(viewGroup.getContext(), null);
            ul4Var.setIsSingleCell(true);
            ul4Var.setViewType(1);
            zl3Var = ul4Var;
        } else {
            zl3Var = new zl3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = zl3Var;
        return uv6.h(r2, r2, -1, -2);
    }
}
