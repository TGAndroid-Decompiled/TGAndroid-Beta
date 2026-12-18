package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class io4 extends an9 {
    public final po4 c;

    public io4(po4 po4Var) {
        this.c = po4Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        po4 po4Var = this.c;
        ArrayList arrayList = po4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!po4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        if (co9Var.f == 0) {
            yk3 yk3Var = (yk3) co9Var.a;
            po4 po4Var = this.c;
            ug7 ug7Var = (ug7) po4Var.f.get(i);
            yk3Var.R = po4Var.t0;
            yk3Var.c0(ug7.B0(ug7Var.k), ug7Var, ug7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yk3Var.v2 = z;
            if (yk3Var.getMessage() != null && yk3Var.getMessage().f1() == ug7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            yk3Var.getViewTreeObserver().addOnPreDrawListener(new h62(this, yk3Var, ug7Var, z2, (byte) 1));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        uq3 uq3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new og5(viewGroup.getContext(), null);
                r2.setText(on6.M0(2131745360, null));
                return ny6.g(r2, r2, -1, -2);
            }
            ?? js4Var = new js4(viewGroup.getContext(), null);
            js4Var.setIsSingleCell(true);
            js4Var.setViewType(1);
            uq3Var = js4Var;
        } else {
            uq3Var = new uq3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = uq3Var;
        return ny6.g(r2, r2, -1, -2);
    }
}
