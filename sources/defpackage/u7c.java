package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class u7c extends sd9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final z7c e;

    public u7c(z7c z7cVar) {
        this.e = z7cVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        td9 td9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = td9Var.canScrollVertically(-1);
        j48.a(new u62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            td9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.ue9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u7c.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        y7c y7cVar = new y7c(this.e, viewGroup.getContext());
        y7cVar.setLayoutParams(new ge9(-1, -2));
        return new ue9(y7cVar);
    }
}
