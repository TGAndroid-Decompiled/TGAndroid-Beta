package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class te5 extends sb9 {
    public yd2 c;
    public final int d;
    public ArrayList f;
    public fa5 h;
    public final jc5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public te5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.n = jc5Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void E(rc5 rc5Var, boolean z) {
        if (z) {
            if (rc5Var.getRenderer() == null) {
                rc5Var.setRenderer(ld5.c(this.f, this.h, null, null, rc5Var, rc5Var.getParticipant(), this.c, this.n));
            }
        } else if (rc5Var.getRenderer() != null) {
            rc5Var.getRenderer().setTabletGridView(null);
            rc5Var.setRenderer(null);
        }
    }

    public final int F() {
        tb9 tb9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return tb9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return tb9Var.getMeasuredHeight() / 2;
        }
        return (int) (tb9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, fa5 fa5Var) {
        this.f = arrayList;
        this.h = fa5Var;
    }

    public final void H(tb9 tb9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < tb9Var.getChildCount(); i++) {
                View childAt = tb9Var.getChildAt(i);
                if (childAt instanceof rc5) {
                    rc5 rc5Var = (rc5) childAt;
                    if (rc5Var.getParticipant() != null) {
                        E(rc5Var, z);
                    }
                }
            }
        }
    }

    public final void I(tb9 tb9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            k28.a(new h62(this, arrayList2, (byte) 3), true).c(this);
            gl.W3(tb9Var);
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
    public final void t(defpackage.yc9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new yc9(new dc5(this, viewGroup.getContext()));
    }
}
