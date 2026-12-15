package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class sk4 extends fg9 {
    public final zk4 c;

    public sk4(zk4 zk4Var) {
        this.c = zk4Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        zk4 zk4Var = this.c;
        ArrayList arrayList = zk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!zk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        if (hh9Var.f == 0) {
            ki3 ki3Var = (ki3) hh9Var.a;
            zk4 zk4Var = this.c;
            db7 db7Var = (db7) zk4Var.f.get(i);
            ki3Var.O = zk4Var.q0;
            ki3Var.d0(db7.B0(db7Var.k), db7Var, db7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ki3Var.s2 = z;
            if (ki3Var.getMessage() != null && ki3Var.getMessage().f1() == db7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ki3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ki3Var, db7Var, z2, (byte) 1));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new yb5(viewGroup.getContext(), null);
                r2.setText(ki6.M0(2131745396, null));
                return g37.h(r2, r2, -1, -2);
            }
            ?? ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setIsSingleCell(true);
            ro4Var.setViewType(1);
            fo3Var = ro4Var;
        } else {
            fo3Var = new fo3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = fo3Var;
        return g37.h(r2, r2, -1, -2);
    }
}
