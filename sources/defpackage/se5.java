package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class se5 extends pb9 {
    public yd2 c;
    public final int d;
    public ArrayList f;
    public ea5 h;
    public final jc5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public se5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.n = jc5Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return false;
    }

    public final void E(qc5 qc5Var, boolean z) {
        if (z) {
            if (qc5Var.getRenderer() == null) {
                qc5Var.setRenderer(kd5.c(this.f, this.h, null, null, qc5Var, qc5Var.getParticipant(), this.c, this.n));
            }
        } else if (qc5Var.getRenderer() != null) {
            qc5Var.getRenderer().setTabletGridView(null);
            qc5Var.setRenderer(null);
        }
    }

    public final int F() {
        qb9 qb9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return qb9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return qb9Var.getMeasuredHeight() / 2;
        }
        return (int) (qb9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ea5 ea5Var) {
        this.f = arrayList;
        this.h = ea5Var;
    }

    public final void H(qb9 qb9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < qb9Var.getChildCount(); i++) {
                View childAt = qb9Var.getChildAt(i);
                if (childAt instanceof qc5) {
                    qc5 qc5Var = (qc5) childAt;
                    if (qc5Var.getParticipant() != null) {
                        E(qc5Var, z);
                    }
                }
            }
        }
    }

    public final void I(qb9 qb9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            h28.a(new h62(this, arrayList2, (byte) 3), true).c(this);
            gl.W3(qb9Var);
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
    public final void t(defpackage.vc9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se5.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        return new vc9(new dc5(this, viewGroup.getContext()));
    }
}
