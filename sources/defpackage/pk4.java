package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class pk4 extends zf9 {
    public final wk4 c;

    public pk4(wk4 wk4Var) {
        this.c = wk4Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        wk4 wk4Var = this.c;
        ArrayList arrayList = wk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!wk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        boolean z2;
        if (bh9Var.f == 0) {
            ji3 ji3Var = (ji3) bh9Var.a;
            wk4 wk4Var = this.c;
            xa7 xa7Var = (xa7) wk4Var.f.get(i);
            ji3Var.O = wk4Var.q0;
            ji3Var.d0(xa7.B0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ji3Var.s2 = z;
            if (ji3Var.getMessage() != null && ji3Var.getMessage().f1() == xa7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ji3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ji3Var, xa7Var, z2, (byte) 1));
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new sb5(viewGroup.getContext(), null);
                r2.setText(fi6.M0(2131745396, null));
                return a37.h(r2, r2, -1, -2);
            }
            ?? oo4Var = new oo4(viewGroup.getContext(), null);
            oo4Var.setIsSingleCell(true);
            oo4Var.setViewType(1);
            fo3Var = oo4Var;
        } else {
            fo3Var = new fo3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = fo3Var;
        return a37.h(r2, r2, -1, -2);
    }
}
