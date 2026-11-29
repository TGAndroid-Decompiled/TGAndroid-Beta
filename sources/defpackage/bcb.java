package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class bcb extends t99 {
    public final ccb c;

    public bcb(ccb ccbVar) {
        this.c = ccbVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 2) {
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
    public final void t(defpackage.xa9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bcb.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int L;
        ccb ccbVar = this.c;
        if (i != 0 && i != 1) {
            view = new vcb(ccbVar.getContext(), ccbVar.J0);
        } else {
            view = new View(ccbVar.getContext());
            if (i == 0) {
                L = (hm.q.y + hm.m) - hm.L(306.0f);
            } else {
                L = hm.L(54.0f);
            }
            view.setLayoutParams(new ja9(-1, L));
        }
        return new xa9(view);
    }
}
