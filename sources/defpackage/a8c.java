package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class a8c extends be9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final f8c e;

    public a8c(f8c f8cVar) {
        this.e = f8cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ce9 ce9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ce9Var.canScrollVertically(-1);
        p48.a(new z62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            ce9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.ef9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a8c.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        e8c e8cVar = new e8c(this.e, viewGroup.getContext());
        e8cVar.setLayoutParams(new qe9(-1, -2));
        return new ef9(e8cVar);
    }
}
