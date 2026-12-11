package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class dk4 extends xe9 {
    public final kk4 c;

    public dk4(kk4 kk4Var) {
        this.c = kk4Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        if (zf9Var.f == 0) {
            xh3 xh3Var = (xh3) zf9Var.a;
            kk4 kk4Var = this.c;
            ca7 ca7Var = (ca7) kk4Var.f.get(i);
            xh3Var.O = kk4Var.q0;
            xh3Var.d0(ca7.B0(ca7Var.k), ca7Var, ca7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xh3Var.s2 = z;
            if (xh3Var.getMessage() != null && xh3Var.getMessage().f1() == ca7Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            xh3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, xh3Var, ca7Var, z2, (byte) 1));
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        sn3 sn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new ab5(viewGroup.getContext(), null);
                r2.setText(jh6.M0(2131745412, null));
                return xz6.h(r2, r2, -1, -2);
            }
            ?? ao4Var = new ao4(viewGroup.getContext(), null);
            ao4Var.setIsSingleCell(true);
            ao4Var.setViewType(1);
            sn3Var = ao4Var;
        } else {
            sn3Var = new sn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = sn3Var;
        return xz6.h(r2, r2, -1, -2);
    }
}
