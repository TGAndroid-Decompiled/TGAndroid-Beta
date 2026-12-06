package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class bg5 extends be9 {
    public qe2 c;
    public final int d;
    public ArrayList f;
    public ob5 h;
    public final td5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public bg5(qe2 qe2Var, int i, td5 td5Var) {
        this.c = qe2Var;
        this.d = i;
        this.n = td5Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void E(ae5 ae5Var, boolean z) {
        if (z) {
            if (ae5Var.getRenderer() == null) {
                ae5Var.setRenderer(te5.c(this.f, this.h, null, null, ae5Var, ae5Var.getParticipant(), this.c, this.n));
            }
        } else if (ae5Var.getRenderer() != null) {
            ae5Var.getRenderer().setTabletGridView(null);
            ae5Var.setRenderer(null);
        }
    }

    public final int F() {
        ce9 ce9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return ce9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return ce9Var.getMeasuredHeight() / 2;
        }
        return (int) (ce9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ob5 ob5Var) {
        this.f = arrayList;
        this.h = ob5Var;
    }

    public final void H(ce9 ce9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                View childAt = ce9Var.getChildAt(i);
                if (childAt instanceof ae5) {
                    ae5 ae5Var = (ae5) childAt;
                    if (ae5Var.getParticipant() != null) {
                        E(ae5Var, z);
                    }
                }
            }
        }
    }

    public final void I(ce9 ce9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            p48.a(new z62(this, arrayList2, (byte) 3), true).c(this);
            ul.X3(ce9Var);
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
    public final void t(defpackage.ef9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg5.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new nd5(this, viewGroup.getContext()));
    }
}
