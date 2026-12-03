package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class mj4 extends kc9 {
    public final tj4 c;

    public mj4(tj4 tj4Var) {
        this.c = tj4Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        tj4 tj4Var = this.c;
        ArrayList arrayList = tj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!tj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        if (od9Var.f == 0) {
            mh3 mh3Var = (mh3) od9Var.a;
            tj4 tj4Var = this.c;
            s87 s87Var = (s87) tj4Var.f.get(i);
            mh3Var.P = tj4Var.q0;
            mh3Var.f0(s87.B0(s87Var.k), s87Var, s87Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mh3Var.t2 = z;
            if (mh3Var.getMessage() != null && mh3Var.getMessage().e1() == s87Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, s87Var, z2, (byte) 1));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new g95(viewGroup.getContext(), null);
                r2.setText(of6.M0(2131745471, null));
                return my6.h(r2, r2, -1, -2);
            }
            ?? kn4Var = new kn4(viewGroup.getContext(), null);
            kn4Var.setIsSingleCell(true);
            kn4Var.setViewType(1);
            kn3Var = kn4Var;
        } else {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = kn3Var;
        return my6.h(r2, r2, -1, -2);
    }
}
