package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class vsb extends no9 {
    public final wsb c;

    public vsb(wsb wsbVar) {
        this.c = wsbVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.l1.size() + 2;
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
    public final void t(defpackage.pp9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsb.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        wsb wsbVar = this.c;
        if (i != 0 && i != 1) {
            view = new otb(wsbVar.getContext(), wsbVar.K0);
        } else {
            view = new View(wsbVar.getContext());
            if (i == 0) {
                M = (an.q.y + an.m) - an.M(306.0f);
            } else {
                M = an.M(54.0f);
            }
            view.setLayoutParams(new bp9(-1, M));
        }
        return new pp9(view);
    }
}
