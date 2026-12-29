package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class pl4 extends bh9 {
    public final vl4 c;

    public pl4(vl4 vl4Var) {
        this.c = vl4Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        vl4 vl4Var = this.c;
        ArrayList arrayList = vl4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vl4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        if (ci9Var.f == 0) {
            yi3 yi3Var = (yi3) ci9Var.a;
            vl4 vl4Var = this.c;
            dc7 dc7Var = (dc7) vl4Var.f.get(i);
            yi3Var.R = vl4Var.t0;
            yi3Var.d0(dc7.E0(dc7Var.k), dc7Var, dc7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yi3Var.w2 = z;
            if (yi3Var.getMessage() != null && yi3Var.getMessage().j1() == dc7Var.j1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            yi3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, yi3Var, dc7Var, z2, (byte) 1));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        so3 so3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new kd5(viewGroup.getContext(), null);
                r2.setText(fj6.M0(2131745285, null));
                return zt6.i(r2, r2, -1, -2);
            }
            ?? lp4Var = new lp4(viewGroup.getContext(), null);
            lp4Var.setIsSingleCell(true);
            lp4Var.setViewType(1);
            so3Var = lp4Var;
        } else {
            so3Var = new so3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = so3Var;
        return zt6.i(r2, r2, -1, -2);
    }
}
