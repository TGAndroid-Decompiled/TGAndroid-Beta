package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class g4c extends qa9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final l4c e;

    public g4c(l4c l4cVar) {
        this.e = l4cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ra9 ra9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ra9Var.canScrollVertically(-1);
        g18.a(new p52(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            ra9Var.y0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.ub9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4c.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        k4c k4cVar = new k4c(this.e, viewGroup.getContext());
        k4cVar.setLayoutParams(new gb9(-1, -2));
        return new ub9(k4cVar);
    }
}
