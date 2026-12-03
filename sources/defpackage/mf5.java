package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mf5 extends kc9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public ya5 h;
    public final dd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public mf5(le2 le2Var, int i, dd5 dd5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = dd5Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final void E(kd5 kd5Var, boolean z) {
        if (z) {
            if (kd5Var.getRenderer() == null) {
                kd5Var.setRenderer(ee5.c(this.f, this.h, null, null, kd5Var, kd5Var.getParticipant(), this.c, this.n));
            }
        } else if (kd5Var.getRenderer() != null) {
            kd5Var.getRenderer().setTabletGridView(null);
            kd5Var.setRenderer(null);
        }
    }

    public final int F() {
        lc9 lc9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return lc9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return lc9Var.getMeasuredHeight() / 2;
        }
        return (int) (lc9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ya5 ya5Var) {
        this.f = arrayList;
        this.h = ya5Var;
    }

    public final void H(lc9 lc9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < lc9Var.getChildCount(); i++) {
                View childAt = lc9Var.getChildAt(i);
                if (childAt instanceof kd5) {
                    kd5 kd5Var = (kd5) childAt;
                    if (kd5Var.getParticipant() != null) {
                        E(kd5Var, z);
                    }
                }
            }
        }
    }

    public final void I(lc9 lc9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            a38.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            ol.W3(lc9Var);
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
    public final void t(defpackage.od9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf5.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new xc5(this, viewGroup.getContext()));
    }
}
