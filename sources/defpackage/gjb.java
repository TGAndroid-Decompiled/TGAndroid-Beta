package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class gjb extends dg9 {
    public final hjb c;

    public gjb(hjb hjbVar) {
        this.c = hjbVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 2) {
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
    public final void t(defpackage.fh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjb.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        hjb hjbVar = this.c;
        if (i != 0 && i != 1) {
            view = new akb(hjbVar.getContext(), hjbVar.H0);
        } else {
            view = new View(hjbVar.getContext());
            if (i == 0) {
                M = (bm.q.y + bm.m) - bm.M(306.0f);
            } else {
                M = bm.M(54.0f);
            }
            view.setLayoutParams(new rg9(-1, M));
        }
        return new fh9(view);
    }
}
