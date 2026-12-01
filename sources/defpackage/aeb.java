package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class aeb extends pb9 {
    public final beb c;

    public aeb(beb bebVar) {
        this.c = bebVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 2) {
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
    public final void t(defpackage.vc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aeb.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        beb bebVar = this.c;
        if (i != 0 && i != 1) {
            view = new ueb(bebVar.getContext(), bebVar.H0);
        } else {
            view = new View(bebVar.getContext());
            if (i == 0) {
                M = (gl.q.y + gl.m) - gl.M(306.0f);
            } else {
                M = gl.M(54.0f);
            }
            view.setLayoutParams(new hc9(-1, M));
        }
        return new vc9(view);
    }
}
