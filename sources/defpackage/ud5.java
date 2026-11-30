package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ud5 extends qa9 {
    public ed2 c;
    public final int d;
    public ArrayList f;
    public h95 h;
    public final lb5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ud5(ed2 ed2Var, int i, lb5 lb5Var) {
        this.c = ed2Var;
        this.d = i;
        this.n = lb5Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void E(sb5 sb5Var, boolean z) {
        if (z) {
            if (sb5Var.getRenderer() == null) {
                sb5Var.setRenderer(mc5.c(this.f, this.h, null, null, sb5Var, sb5Var.getParticipant(), this.c, this.n));
            }
        } else if (sb5Var.getRenderer() != null) {
            sb5Var.getRenderer().setTabletGridView(null);
            sb5Var.setRenderer(null);
        }
    }

    public final int F() {
        ra9 ra9Var = this.n.f4;
        int size = this.e.size();
        if (size <= 1) {
            return ra9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return ra9Var.getMeasuredHeight() / 2;
        }
        return (int) (ra9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, h95 h95Var) {
        this.f = arrayList;
        this.h = h95Var;
    }

    public final void H(ra9 ra9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                View childAt = ra9Var.getChildAt(i);
                if (childAt instanceof sb5) {
                    sb5 sb5Var = (sb5) childAt;
                    if (sb5Var.getParticipant() != null) {
                        E(sb5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ra9 ra9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            g18.a(new p52(this, arrayList2, (byte) 3), true).c(this);
            hl.W3(ra9Var);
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
    public final void t(defpackage.ub9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud5.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new fb5(this, viewGroup.getContext()));
    }
}
