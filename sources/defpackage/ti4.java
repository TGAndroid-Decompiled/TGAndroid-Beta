package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ti4 extends sb9 {
    public final aj4 c;

    public ti4(aj4 aj4Var) {
        this.c = aj4Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        aj4 aj4Var = this.c;
        ArrayList arrayList = aj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!aj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        if (yc9Var.f == 0) {
            tg3 tg3Var = (tg3) yc9Var.a;
            aj4 aj4Var = this.c;
            a87 a87Var = (a87) aj4Var.f.get(i);
            tg3Var.P = aj4Var.q0;
            tg3Var.e0(a87.B0(a87Var.k), a87Var, a87Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            tg3Var.t2 = z;
            if (tg3Var.getMessage() != null && tg3Var.getMessage().e1() == a87Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tg3Var.getViewTreeObserver().addOnPreDrawListener(new n42(this, tg3Var, a87Var, z2, (byte) 1));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm3 sm3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new n85(viewGroup.getContext(), null);
                r2.setText(ve6.M0(2131745476, null));
                return sw6.h(r2, r2, -1, -2);
            }
            ?? sm4Var = new sm4(viewGroup.getContext(), null);
            sm4Var.setIsSingleCell(true);
            sm4Var.setViewType(1);
            sm3Var = sm4Var;
        } else {
            sm3Var = new sm3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = sm3Var;
        return sw6.h(r2, r2, -1, -2);
    }
}
