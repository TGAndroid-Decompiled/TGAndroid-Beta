package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class i5c extends pb9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final n5c e;

    public i5c(n5c n5cVar) {
        this.e = n5cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        qb9 qb9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = qb9Var.canScrollVertically(-1);
        h28.a(new h62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            qb9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.vc9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5c.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        m5c m5cVar = new m5c(this.e, viewGroup.getContext());
        m5cVar.setLayoutParams(new hc9(-1, -2));
        return new vc9(m5cVar);
    }
}
