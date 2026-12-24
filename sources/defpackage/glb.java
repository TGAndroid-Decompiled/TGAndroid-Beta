package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class glb extends ai9 {
    public final hlb c;

    public glb(hlb hlbVar) {
        this.c = hlbVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 2) {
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
    public final void t(defpackage.cj9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.glb.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        hlb hlbVar = this.c;
        if (i != 0 && i != 1) {
            view = new amb(hlbVar.getContext(), hlbVar.H0);
        } else {
            view = new View(hlbVar.getContext());
            if (i == 0) {
                M = (bm.q.y + bm.m) - bm.M(306.0f);
            } else {
                M = bm.M(54.0f);
            }
            view.setLayoutParams(new oi9(-1, M));
        }
        return new cj9(view);
    }
}
