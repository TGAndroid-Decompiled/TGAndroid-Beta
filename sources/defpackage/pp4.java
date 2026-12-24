package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class pp4 extends to9 {
    public final xp4 c;

    public pp4(xp4 xp4Var) {
        this.c = xp4Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        xp4 xp4Var = this.c;
        ArrayList arrayList = xp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!xp4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        if (vp9Var.f == 0) {
            cm3 cm3Var = (cm3) vp9Var.a;
            xp4 xp4Var = this.c;
            fi7 fi7Var = (fi7) xp4Var.f.get(i);
            cm3Var.R = xp4Var.t0;
            cm3Var.b0(fi7.E0(fi7Var.k), fi7Var, fi7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            cm3Var.v2 = z;
            if (cm3Var.getMessage() != null && cm3Var.getMessage().i1() == fi7Var.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            cm3Var.getViewTreeObserver().addOnPreDrawListener(new e72(this, cm3Var, fi7Var, z2, (byte) 1));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        yr3 yr3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new vh5(viewGroup.getContext(), null);
                r2.setText(xo6.M0(2131745315, null));
                return yz6.g(r2, r2, -1, -2);
            }
            ?? pt4Var = new pt4(viewGroup.getContext(), null);
            pt4Var.setIsSingleCell(true);
            pt4Var.setViewType(1);
            yr3Var = pt4Var;
        } else {
            yr3Var = new yr3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = yr3Var;
        return yz6.g(r2, r2, -1, -2);
    }
}
