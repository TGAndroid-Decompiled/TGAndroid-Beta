package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class si4 extends tb9 {
    public final zi4 c;

    public si4(zi4 zi4Var) {
        this.c = zi4Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        zi4 zi4Var = this.c;
        ArrayList arrayList = zi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!zi4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        if (zc9Var.f == 0) {
            tg3 tg3Var = (tg3) zc9Var.a;
            zi4 zi4Var = this.c;
            z77 z77Var = (z77) zi4Var.f.get(i);
            tg3Var.P = zi4Var.q0;
            tg3Var.e0(z77.B0(z77Var.k), z77Var, z77Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            tg3Var.t2 = z;
            if (tg3Var.getMessage() != null && tg3Var.getMessage().e1() == z77Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            tg3Var.getViewTreeObserver().addOnPreDrawListener(new n42(this, tg3Var, z77Var, z2, (byte) 1));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm3 rm3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new m85(viewGroup.getContext(), null);
                r2.setText(ue6.M0(2131745474, null));
                return rw6.h(r2, r2, -1, -2);
            }
            ?? rm4Var = new rm4(viewGroup.getContext(), null);
            rm4Var.setIsSingleCell(true);
            rm4Var.setViewType(1);
            rm3Var = rm4Var;
        } else {
            rm3Var = new rm3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = rm3Var;
        return rw6.h(r2, r2, -1, -2);
    }
}
