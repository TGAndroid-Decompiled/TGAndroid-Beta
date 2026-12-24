package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class ctb extends to9 {
    public final dtb c;

    public ctb(dtb dtbVar) {
        this.c = dtbVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 2) {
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
    public final void t(defpackage.vp9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctb.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        dtb dtbVar = this.c;
        if (i != 0 && i != 1) {
            view = new vtb(dtbVar.getContext(), dtbVar.K0);
        } else {
            view = new View(dtbVar.getContext());
            if (i == 0) {
                M = (cn.q.y + cn.m) - cn.M(306.0f);
            } else {
                M = cn.M(54.0f);
            }
            view.setLayoutParams(new hp9(-1, M));
        }
        return new vp9(view);
    }
}
