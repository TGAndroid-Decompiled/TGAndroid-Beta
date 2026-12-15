package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class ijb extends fg9 {
    public final jjb c;

    public ijb(jjb jjbVar) {
        this.c = jjbVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 2) {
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
    public final void t(defpackage.hh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijb.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        jjb jjbVar = this.c;
        if (i != 0 && i != 1) {
            view = new ckb(jjbVar.getContext(), jjbVar.H0);
        } else {
            view = new View(jjbVar.getContext());
            if (i == 0) {
                M = (bm.q.y + bm.m) - bm.M(306.0f);
            } else {
                M = bm.M(54.0f);
            }
            view.setLayoutParams(new tg9(-1, M));
        }
        return new hh9(view);
    }
}
