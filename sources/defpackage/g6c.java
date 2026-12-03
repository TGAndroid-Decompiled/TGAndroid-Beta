package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class g6c extends lc9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final l6c e;

    public g6c(l6c l6cVar) {
        this.e = l6cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        mc9 mc9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = mc9Var.canScrollVertically(-1);
        b38.a(new v62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            mc9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.pd9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6c.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        k6c k6cVar = new k6c(this.e, viewGroup.getContext());
        k6cVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(k6cVar);
    }
}
