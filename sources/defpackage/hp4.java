package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class hp4 extends no9 {
    public final op4 c;

    public hp4(op4 op4Var) {
        this.c = op4Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        op4 op4Var = this.c;
        ArrayList arrayList = op4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!op4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        if (pp9Var.f == 0) {
            vl3 vl3Var = (vl3) pp9Var.a;
            op4 op4Var = this.c;
            vh7 vh7Var = (vh7) op4Var.f.get(i);
            vl3Var.R = op4Var.t0;
            vl3Var.b0(vh7.E0(vh7Var.k), vh7Var, vh7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            vl3Var.w2 = z;
            if (vl3Var.getMessage() != null && vl3Var.getMessage().i1() == vh7Var.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            vl3Var.getViewTreeObserver().addOnPreDrawListener(new x62(this, vl3Var, vh7Var, z2, (byte) 1));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        sr3 sr3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new mh5(viewGroup.getContext(), null);
                r2.setText(qo6.M0(2131745318, null));
                return qz6.h(r2, r2, -1, -2);
            }
            ?? it4Var = new it4(viewGroup.getContext(), null);
            it4Var.setIsSingleCell(true);
            it4Var.setViewType(1);
            sr3Var = it4Var;
        } else {
            sr3Var = new sr3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = sr3Var;
        return qz6.h(r2, r2, -1, -2);
    }
}
