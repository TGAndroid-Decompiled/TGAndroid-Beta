package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class f6c extends kc9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final k6c e;

    public f6c(k6c k6cVar) {
        this.e = k6cVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        lc9 lc9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = lc9Var.canScrollVertically(-1);
        a38.a(new u62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            lc9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.od9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f6c.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        j6c j6cVar = new j6c(this.e, viewGroup.getContext());
        j6cVar.setLayoutParams(new ad9(-1, -2));
        return new od9(j6cVar);
    }
}
