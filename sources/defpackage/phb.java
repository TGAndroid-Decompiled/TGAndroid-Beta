package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class phb extends gf9 {
    public final qhb c;

    public phb(qhb qhbVar) {
        this.c = qhbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i1.size() + 2;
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
    public final void t(defpackage.ig9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phb.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        qhb qhbVar = this.c;
        if (i != 0 && i != 1) {
            view = new jib(qhbVar.getContext(), qhbVar.H0);
        } else {
            view = new View(qhbVar.getContext());
            if (i == 0) {
                M = (bm.q.y + bm.m) - bm.M(306.0f);
            } else {
                M = bm.M(54.0f);
            }
            view.setLayoutParams(new uf9(-1, M));
        }
        return new ig9(view);
    }
}
