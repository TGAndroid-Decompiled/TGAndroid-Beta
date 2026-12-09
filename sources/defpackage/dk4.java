package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class dk4 extends gf9 {
    public final kk4 c;

    public dk4(kk4 kk4Var) {
        this.c = kk4Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        kk4 kk4Var = this.c;
        ArrayList arrayList = kk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!kk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        if (ig9Var.f == 0) {
            yh3 yh3Var = (yh3) ig9Var.a;
            kk4 kk4Var = this.c;
            pa7 pa7Var = (pa7) kk4Var.f.get(i);
            yh3Var.O = kk4Var.q0;
            yh3Var.d0(pa7.B0(pa7Var.k), pa7Var, pa7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yh3Var.s2 = z;
            if (yh3Var.getMessage() != null && yh3Var.getMessage().f1() == pa7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            yh3Var.getViewTreeObserver().addOnPreDrawListener(new j52(this, yh3Var, pa7Var, z2, (byte) 1));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        tn3 tn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new bb5(viewGroup.getContext(), null);
                r2.setText(kh6.M0(2131745420, null));
                return j07.h(r2, r2, -1, -2);
            }
            ?? bo4Var = new bo4(viewGroup.getContext(), null);
            bo4Var.setIsSingleCell(true);
            bo4Var.setViewType(1);
            tn3Var = bo4Var;
        } else {
            tn3Var = new tn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = tn3Var;
        return j07.h(r2, r2, -1, -2);
    }
}
