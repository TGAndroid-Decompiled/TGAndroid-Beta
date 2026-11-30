package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class ubb extends k99 {
    public final vbb c;

    public ubb(vbb vbbVar) {
        this.c = vbbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 2) {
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
    public final void t(defpackage.na9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ubb.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        vbb vbbVar = this.c;
        if (i != 0 && i != 1) {
            view = new ncb(vbbVar.getContext(), vbbVar.J0);
        } else {
            view = new View(vbbVar.getContext());
            if (i == 0) {
                M = (gl.q.y + gl.m) - gl.M(306.0f);
            } else {
                M = gl.M(54.0f);
            }
            view.setLayoutParams(new z99(-1, M));
        }
        return new na9(view);
    }
}
