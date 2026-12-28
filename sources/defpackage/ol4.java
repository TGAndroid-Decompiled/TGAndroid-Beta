package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ol4 extends jf9 {
    public final ul4 c;

    public ol4(ul4 ul4Var) {
        this.c = ul4Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        ul4 ul4Var = this.c;
        ArrayList arrayList = ul4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ul4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        if (kg9Var.f == 0) {
            xi3 xi3Var = (xi3) kg9Var.a;
            ul4 ul4Var = this.c;
            xa7 xa7Var = (xa7) ul4Var.f.get(i);
            xi3Var.R = ul4Var.t0;
            xi3Var.d0(xa7.E0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xi3Var.w2 = z;
            if (xi3Var.getMessage() != null && xi3Var.getMessage().j1() == xa7Var.j1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            xi3Var.getViewTreeObserver().addOnPreDrawListener(new z42(this, xi3Var, xa7Var, z2, (byte) 1));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        ro3 ro3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new id5(viewGroup.getContext(), null);
                r2.setText(ki6.M0(2131745318, null));
                return ss6.i(r2, r2, -1, -2);
            }
            ?? kp4Var = new kp4(viewGroup.getContext(), null);
            kp4Var.setIsSingleCell(true);
            kp4Var.setViewType(1);
            ro3Var = kp4Var;
        } else {
            ro3Var = new ro3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = ro3Var;
        return ss6.i(r2, r2, -1, -2);
    }
}
