package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qi5 extends ai9 {
    public ze2 c;
    public final int d;
    public ArrayList f;
    public de5 h;
    public final jg5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public qi5(ze2 ze2Var, int i, jg5 jg5Var) {
        this.c = ze2Var;
        this.d = i;
        this.n = jg5Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void E(qg5 qg5Var, boolean z) {
        if (z) {
            if (qg5Var.getRenderer() == null) {
                qg5Var.setRenderer(jh5.c(this.f, this.h, null, null, qg5Var, qg5Var.getParticipant(), this.c, this.n));
            }
        } else if (qg5Var.getRenderer() != null) {
            qg5Var.getRenderer().setTabletGridView(null);
            qg5Var.setRenderer(null);
        }
    }

    public final int F() {
        bi9 bi9Var = this.n.b4;
        int size = this.e.size();
        if (size <= 1) {
            return bi9Var.getMeasuredHeight();
        }
        if (size <= 4) {
            return bi9Var.getMeasuredHeight() / 2;
        }
        return (int) (bi9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, de5 de5Var) {
        this.f = arrayList;
        this.h = de5Var;
    }

    public final void H(bi9 bi9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < bi9Var.getChildCount(); i++) {
                View childAt = bi9Var.getChildAt(i);
                if (childAt instanceof qg5) {
                    qg5 qg5Var = (qg5) childAt;
                    if (qg5Var.getParticipant() != null) {
                        E(qg5Var, z);
                    }
                }
            }
        }
    }

    public final void I(bi9 bi9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            kw7.a(new u62(this, arrayList2, (byte) 4), true).c(this);
            bm.Z3(bi9Var);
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
    public final void t(defpackage.cj9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi5.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new dg5(this, viewGroup.getContext()));
    }
}
