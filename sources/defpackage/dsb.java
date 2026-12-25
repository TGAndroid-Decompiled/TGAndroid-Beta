package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class dsb extends tn9 {
    public final esb c;

    public dsb(esb esbVar) {
        this.c = esbVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 2) {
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
    public final void t(defpackage.vo9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsb.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        esb esbVar = this.c;
        if (i != 0 && i != 1) {
            view = new xsb(esbVar.getContext(), esbVar.K0);
        } else {
            view = new View(esbVar.getContext());
            if (i == 0) {
                M = (cn.q.y + cn.m) - cn.M(306.0f);
            } else {
                M = cn.M(54.0f);
            }
            view.setLayoutParams(new ho9(-1, M));
        }
        return new vo9(view);
    }
}
