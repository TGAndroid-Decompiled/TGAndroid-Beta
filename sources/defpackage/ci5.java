package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ci5 extends cg9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public qd5 h;
    public final uf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ci5(ze2 ze2Var, int i, uf5 uf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = uf5Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    public final void E(bg5 bg5Var, boolean z) {
        if (z) {
            if (bg5Var.getRenderer() == null) {
                bg5Var.setRenderer(vg5.c(this.f, this.h, null, null, bg5Var, bg5Var.getParticipant(), this.c, this.n));
            }
        } else if (bg5Var.getRenderer() != null) {
            bg5Var.getRenderer().setTabletGridView(null);
            bg5Var.setRenderer(null);
        }
    }

    public final int F() {
        dg9 dg9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return dg9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return dg9Var.getMeasuredHeight() / 2;
        }
        return (int) (dg9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, qd5 qd5Var) {
        this.f = arrayList;
        this.h = qd5Var;
    }

    public final void H(dg9 dg9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < dg9Var.getChildCount(); i++) {
                View childAt = dg9Var.getChildAt(i);
                if (childAt instanceof bg5) {
                    bg5 bg5Var = (bg5) childAt;
                    if (bg5Var.getParticipant() != null) {
                        E(bg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(dg9 dg9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            q68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(dg9Var);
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
    public final void t(defpackage.eh9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci5.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new eh9(new of5(this, viewGroup.getContext()));
    }
}
