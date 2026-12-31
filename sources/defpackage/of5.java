package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class of5 extends qb9 {
    public ed2 c;
    public final int d;
    public ArrayList f;
    public dc5 h;
    public final rd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public of5(ed2 ed2Var, int i, rd5 rd5Var) {
        this.c = ed2Var;
        this.d = i;
        this.n = rd5Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void E(xd5 xd5Var, boolean z) {
        if (z) {
            if (xd5Var.getRenderer() == null) {
                xd5Var.setRenderer(qe5.c(this.f, this.h, null, null, xd5Var, xd5Var.getParticipant(), this.c, this.n));
            }
        } else if (xd5Var.getRenderer() != null) {
            xd5Var.getRenderer().setTabletGridView(null);
            xd5Var.setRenderer(null);
        }
    }

    public final int F() {
        rb9 rb9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return rb9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return rb9Var.getMeasuredHeight() / 2;
        }
        return (int) (rb9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, dc5 dc5Var) {
        this.f = arrayList;
        this.h = dc5Var;
    }

    public final void H(rb9 rb9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                View childAt = rb9Var.getChildAt(i);
                if (childAt instanceof xd5) {
                    xd5 xd5Var = (xd5) childAt;
                    if (xd5Var.getParticipant() != null) {
                        E(xd5Var, z);
                    }
                }
            }
        }
    }

    public final void I(rb9 rb9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            f48.a(new p52(this, arrayList2, (byte) 3), true).c(this);
            pm.a4(rb9Var);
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
    public final void t(defpackage.rc9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of5.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new rc9(new ld5(this, viewGroup.getContext()));
    }
}
