package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class adb extends qa9 {
    public final bdb c;

    public adb(bdb bdbVar) {
        this.c = bdbVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.m1.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ub9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.adb.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        bdb bdbVar = this.c;
        if (i != 0 && i != 1) {
            view = new tdb(bdbVar.getContext(), bdbVar.J0);
        } else {
            view = new View(bdbVar.getContext());
            if (i == 0) {
                M = (hl.q.y + hl.m) - hl.M(306.0f);
            } else {
                M = hl.M(54.0f);
            }
            view.setLayoutParams(new gb9(-1, M));
        }
        return new ub9(view);
    }
}
