package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class lgb extends sd9 {
    public final mgb c;

    public lgb(mgb mgbVar) {
        this.c = mgbVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 2) {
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
    public final void t(defpackage.ue9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lgb.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        mgb mgbVar = this.c;
        if (i != 0 && i != 1) {
            view = new ehb(mgbVar.getContext(), mgbVar.H0);
        } else {
            view = new View(mgbVar.getContext());
            if (i == 0) {
                M = (pl.q.y + pl.m) - pl.M(306.0f);
            } else {
                M = pl.M(54.0f);
            }
            view.setLayoutParams(new ge9(-1, M));
        }
        return new ue9(view);
    }
}
