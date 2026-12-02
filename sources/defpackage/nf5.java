package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nf5 extends lc9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public za5 h;
    public final ed5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public nf5(le2 le2Var, int i, ed5 ed5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = ed5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void E(ld5 ld5Var, boolean z) {
        if (z) {
            if (ld5Var.getRenderer() == null) {
                ld5Var.setRenderer(fe5.c(this.f, this.h, null, null, ld5Var, ld5Var.getParticipant(), this.c, this.n));
            }
        } else if (ld5Var.getRenderer() != null) {
            ld5Var.getRenderer().setTabletGridView(null);
            ld5Var.setRenderer(null);
        }
    }

    public final int F() {
        mc9 mc9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return mc9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return mc9Var.getMeasuredHeight() / 2;
        }
        return (int) (mc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, za5 za5Var) {
        this.f = arrayList;
        this.h = za5Var;
    }

    public final void H(mc9 mc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof ld5) {
                    ld5 ld5Var = (ld5) childAt;
                    if (ld5Var.getParticipant() != null) {
                        E(ld5Var, z);
                    }
                }
            }
        }
    }

    public final void I(mc9 mc9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            b38.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            ol.W3(mc9Var);
            return;
        }
        arrayList.clear();
        arrayList.addAll(this.c.f);
        f();
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final void t(defpackage.pd9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new yc5(this, viewGroup.getContext()));
    }
}
