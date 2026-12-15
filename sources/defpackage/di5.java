package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class di5 extends dg9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public rd5 h;
    public final vf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public di5(ze2 ze2Var, int i, vf5 vf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = vf5Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    public final void E(cg5 cg5Var, boolean z) {
        if (z) {
            if (cg5Var.getRenderer() == null) {
                cg5Var.setRenderer(wg5.c(this.f, this.h, null, null, cg5Var, cg5Var.getParticipant(), this.c, this.n));
            }
        } else if (cg5Var.getRenderer() != null) {
            cg5Var.getRenderer().setTabletGridView(null);
            cg5Var.setRenderer(null);
        }
    }

    public final int F() {
        eg9 eg9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return eg9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return eg9Var.getMeasuredHeight() / 2;
        }
        return (int) (eg9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, rd5 rd5Var) {
        this.f = arrayList;
        this.h = rd5Var;
    }

    public final void H(eg9 eg9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < eg9Var.getChildCount(); i++) {
                View childAt = eg9Var.getChildAt(i);
                if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (cg5Var.getParticipant() != null) {
                        E(cg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(eg9 eg9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            r68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(eg9Var);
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
    public final void t(defpackage.fh9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di5.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new fh9(new pf5(this, viewGroup.getContext()));
    }
}
