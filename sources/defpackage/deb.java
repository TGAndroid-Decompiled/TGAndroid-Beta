package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class deb extends sb9 {
    public final eeb c;

    public deb(eeb eebVar) {
        this.c = eebVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 2) {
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
    public final void t(defpackage.yc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.deb.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        eeb eebVar = this.c;
        if (i != 0 && i != 1) {
            view = new xeb(eebVar.getContext(), eebVar.H0);
        } else {
            view = new View(eebVar.getContext());
            if (i == 0) {
                M = (gl.q.y + gl.m) - gl.M(306.0f);
            } else {
                M = gl.M(54.0f);
            }
            view.setLayoutParams(new kc9(-1, M));
        }
        return new yc9(view);
    }
}
