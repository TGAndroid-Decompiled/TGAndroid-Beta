package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qc5 extends k99 {
    public dd2 c;
    public final int d;
    public ArrayList f;
    public d85 h;
    public final ha5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public qc5(dd2 dd2Var, int i, ha5 ha5Var) {
        this.c = dd2Var;
        this.d = i;
        this.n = ha5Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void E(oa5 oa5Var, boolean z) {
        if (z) {
            if (oa5Var.getRenderer() == null) {
                oa5Var.setRenderer(hb5.c(this.f, this.h, null, null, oa5Var, oa5Var.getParticipant(), this.c, this.n));
            }
        } else if (oa5Var.getRenderer() != null) {
            oa5Var.getRenderer().setTabletGridView(null);
            oa5Var.setRenderer(null);
        }
    }

    public final int F() {
        l99 l99Var = this.n.f4;
        int size = this.e.size();
        if (size <= 1) {
            return l99Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return l99Var.getMeasuredHeight() / 2;
        }
        return (int) (l99Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, d85 d85Var) {
        this.f = arrayList;
        this.h = d85Var;
    }

    public final void H(l99 l99Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                View childAt = l99Var.getChildAt(i);
                if (childAt instanceof oa5) {
                    oa5 oa5Var = (oa5) childAt;
                    if (oa5Var.getParticipant() != null) {
                        E(oa5Var, z);
                    }
                }
            }
        }
    }

    public final void I(l99 l99Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            zz7.a(new jk3(this, arrayList2, (byte) 2), true).c(this);
            gl.W3(l99Var);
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
    public final void t(defpackage.na9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc5.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new ba5(this, viewGroup.getContext()));
    }
}
