package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fi5 extends fg9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public td5 h;
    public final xf5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public fi5(ze2 ze2Var, int i, xf5 xf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = xf5Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void E(eg5 eg5Var, boolean z) {
        if (z) {
            if (eg5Var.getRenderer() == null) {
                eg5Var.setRenderer(yg5.c(this.f, this.h, null, null, eg5Var, eg5Var.getParticipant(), this.c, this.n));
            }
        } else if (eg5Var.getRenderer() != null) {
            eg5Var.getRenderer().setTabletGridView(null);
            eg5Var.setRenderer(null);
        }
    }

    public final int F() {
        gg9 gg9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return gg9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return gg9Var.getMeasuredHeight() / 2;
        }
        return (int) (gg9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, td5 td5Var) {
        this.f = arrayList;
        this.h = td5Var;
    }

    public final void H(gg9 gg9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < gg9Var.getChildCount(); i++) {
                View childAt = gg9Var.getChildAt(i);
                if (childAt instanceof eg5) {
                    eg5 eg5Var = (eg5) childAt;
                    if (eg5Var.getParticipant() != null) {
                        E(eg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(gg9 gg9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            t68.a(new z62(this, arrayList2, (byte) 4), true).c(this);
            bm.Y3(gg9Var);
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
    public final void t(defpackage.hh9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi5.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new rf5(this, viewGroup.getContext()));
    }
}
