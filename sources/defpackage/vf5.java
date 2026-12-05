package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vf5 extends sd9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public ib5 h;
    public final nd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public vf5(le2 le2Var, int i, nd5 nd5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = nd5Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    public final void E(ud5 ud5Var, boolean z) {
        if (z) {
            if (ud5Var.getRenderer() == null) {
                ud5Var.setRenderer(ne5.c(this.f, this.h, null, null, ud5Var, ud5Var.getParticipant(), this.c, this.n));
            }
        } else if (ud5Var.getRenderer() != null) {
            ud5Var.getRenderer().setTabletGridView(null);
            ud5Var.setRenderer(null);
        }
    }

    public final int F() {
        td9 td9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return td9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return td9Var.getMeasuredHeight() / 2;
        }
        return (int) (td9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ib5 ib5Var) {
        this.f = arrayList;
        this.h = ib5Var;
    }

    public final void H(td9 td9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < td9Var.getChildCount(); i++) {
                View childAt = td9Var.getChildAt(i);
                if (childAt instanceof ud5) {
                    ud5 ud5Var = (ud5) childAt;
                    if (ud5Var.getParticipant() != null) {
                        E(ud5Var, z);
                    }
                }
            }
        }
    }

    public final void I(td9 td9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            j48.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            pl.X3(td9Var);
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
    public final void t(defpackage.ue9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new hd5(this, viewGroup.getContext()));
    }
}
