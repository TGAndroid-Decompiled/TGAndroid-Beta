package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ok4 extends ai9 {
    public final vk4 c;

    public ok4(vk4 vk4Var) {
        this.c = vk4Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        vk4 vk4Var = this.c;
        ArrayList arrayList = vk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        if (cj9Var.f == 0) {
            ii3 ii3Var = (ii3) cj9Var.a;
            vk4 vk4Var = this.c;
            fc7 fc7Var = (fc7) vk4Var.f.get(i);
            ii3Var.O = vk4Var.q0;
            ii3Var.c0(fc7.E0(fc7Var.k), fc7Var, fc7Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ii3Var.s2 = z;
            if (ii3Var.getMessage() != null && ii3Var.getMessage().i1() == fc7Var.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ii3Var.getViewTreeObserver().addOnPreDrawListener(new z42(this, ii3Var, fc7Var, z2, (byte) 1));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        go3 go3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new ec5(viewGroup.getContext(), null);
                r2.setText(wi6.M0(2131745346, null));
                return j47.h(r2, r2, -1, -2);
            }
            ?? po4Var = new po4(viewGroup.getContext(), null);
            po4Var.setIsSingleCell(true);
            po4Var.setViewType(1);
            go3Var = po4Var;
        } else {
            go3Var = new go3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = go3Var;
        return j47.h(r2, r2, -1, -2);
    }
}
