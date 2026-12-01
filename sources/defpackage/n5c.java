package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class n5c extends tb9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final s5c e;

    public n5c(s5c s5cVar) {
        this.e = s5cVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ub9 ub9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ub9Var.canScrollVertically(-1);
        l28.a(new h62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            ub9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.zc9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n5c.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        r5c r5cVar = new r5c(this.e, viewGroup.getContext());
        r5cVar.setLayoutParams(new lc9(-1, -2));
        return new zc9(r5cVar);
    }
}
