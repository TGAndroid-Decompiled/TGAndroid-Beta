package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class eeb extends tb9 {
    public final feb c;

    public eeb(feb febVar) {
        this.c = febVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 2) {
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
    public final void t(defpackage.zc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        feb febVar = this.c;
        if (i != 0 && i != 1) {
            view = new yeb(febVar.getContext(), febVar.H0);
        } else {
            view = new View(febVar.getContext());
            if (i == 0) {
                M = (gl.q.y + gl.m) - gl.M(306.0f);
            } else {
                M = gl.M(54.0f);
            }
            view.setLayoutParams(new lc9(-1, M));
        }
        return new zc9(view);
    }
}
