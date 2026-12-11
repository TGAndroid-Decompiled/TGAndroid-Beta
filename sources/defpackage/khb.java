package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class khb extends xe9 {
    public final lhb c;

    public khb(lhb lhbVar) {
        this.c = lhbVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 2) {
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
    public final void t(defpackage.zf9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.khb.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        lhb lhbVar = this.c;
        if (i != 0 && i != 1) {
            view = new dib(lhbVar.getContext(), lhbVar.H0);
        } else {
            view = new View(lhbVar.getContext());
            if (i == 0) {
                M = (am.q.y + am.m) - am.M(306.0f);
            } else {
                M = am.M(54.0f);
            }
            view.setLayoutParams(new lf9(-1, M));
        }
        return new zf9(view);
    }
}
