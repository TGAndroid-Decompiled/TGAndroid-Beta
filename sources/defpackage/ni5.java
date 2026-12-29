package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ni5 extends bh9 {
    public oe2 c;
    public final int d;
    public ArrayList f;
    public ye5 h;
    public final og5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ni5(oe2 oe2Var, int i, og5 og5Var) {
        this.c = oe2Var;
        this.d = i;
        this.n = og5Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void E(ug5 ug5Var, boolean z) {
        if (z) {
            if (ug5Var.getRenderer() == null) {
                ug5Var.setRenderer(nh5.c(this.f, this.h, null, null, ug5Var, ug5Var.getParticipant(), this.c, this.n));
            }
        } else if (ug5Var.getRenderer() != null) {
            ug5Var.getRenderer().setTabletGridView(null);
            ug5Var.setRenderer(null);
        }
    }

    public final int F() {
        ch9 ch9Var = this.n.e4;
        int size = this.e.size();
        if (size <= 1) {
            return ch9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return ch9Var.getMeasuredHeight() / 2;
        }
        return (int) (ch9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ye5 ye5Var) {
        this.f = arrayList;
        this.h = ye5Var;
    }

    public final void H(ch9 ch9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                View childAt = ch9Var.getChildAt(i);
                if (childAt instanceof ug5) {
                    ug5 ug5Var = (ug5) childAt;
                    if (ug5Var.getParticipant() != null) {
                        E(ug5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ch9 ch9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            p88.a(new t62(this, arrayList2, (byte) 3), true).c(this);
            nm.a4(ch9Var);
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
    public final void t(defpackage.ci9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni5.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new ci9(new ig5(this, viewGroup.getContext()));
    }
}
