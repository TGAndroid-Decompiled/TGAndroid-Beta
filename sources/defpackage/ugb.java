package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class ugb extends be9 {
    public final vgb c;

    public ugb(vgb vgbVar) {
        this.c = vgbVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 2) {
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
    public final void t(defpackage.ef9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        vgb vgbVar = this.c;
        if (i != 0 && i != 1) {
            view = new nhb(vgbVar.getContext(), vgbVar.H0);
        } else {
            view = new View(vgbVar.getContext());
            if (i == 0) {
                M = (ul.q.y + ul.m) - ul.M(306.0f);
            } else {
                M = ul.M(54.0f);
            }
            view.setLayoutParams(new qe9(-1, M));
        }
        return new ef9(view);
    }
}
