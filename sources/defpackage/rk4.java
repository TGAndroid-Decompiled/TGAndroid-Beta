package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class rk4 extends cg9 {
    public final yk4 c;

    public rk4(yk4 yk4Var) {
        this.c = yk4Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        yk4 yk4Var = this.c;
        ArrayList arrayList = yk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!yk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        if (eh9Var.f == 0) {
            ki3 ki3Var = (ki3) eh9Var.a;
            yk4 yk4Var = this.c;
            ab7 ab7Var = (ab7) yk4Var.f.get(i);
            ki3Var.O = yk4Var.q0;
            ki3Var.d0(ab7.B0(ab7Var.k), ab7Var, ab7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ki3Var.s2 = z;
            if (ki3Var.getMessage() != null && ki3Var.getMessage().f1() == ab7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ki3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ki3Var, ab7Var, z2, (byte) 1));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new ub5(viewGroup.getContext(), null);
                r2.setText(hi6.M0(2131745396, null));
                return d37.h(r2, r2, -1, -2);
            }
            ?? qo4Var = new qo4(viewGroup.getContext(), null);
            qo4Var.setIsSingleCell(true);
            qo4Var.setViewType(1);
            fo3Var = qo4Var;
        } else {
            fo3Var = new fo3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = fo3Var;
        return d37.h(r2, r2, -1, -2);
    }
}
