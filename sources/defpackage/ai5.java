package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ai5 extends zf9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public od5 h;
    public final sf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ai5(ze2 ze2Var, int i, sf5 sf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = sf5Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public final void E(zf5 zf5Var, boolean z) {
        if (z) {
            if (zf5Var.getRenderer() == null) {
                zf5Var.setRenderer(tg5.c(this.f, this.h, null, null, zf5Var, zf5Var.getParticipant(), this.c, this.n));
            }
        } else if (zf5Var.getRenderer() != null) {
            zf5Var.getRenderer().setTabletGridView(null);
            zf5Var.setRenderer(null);
        }
    }

    public final int F() {
        ag9 ag9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return ag9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return ag9Var.getMeasuredHeight() / 2;
        }
        return (int) (ag9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, od5 od5Var) {
        this.f = arrayList;
        this.h = od5Var;
    }

    public final void H(ag9 ag9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ag9Var.getChildCount(); i++) {
                View childAt = ag9Var.getChildAt(i);
                if (childAt instanceof zf5) {
                    zf5 zf5Var = (zf5) childAt;
                    if (zf5Var.getParticipant() != null) {
                        E(zf5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ag9 ag9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            n68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(ag9Var);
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
    public final void t(defpackage.bh9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai5.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new mf5(this, viewGroup.getContext()));
    }
}
