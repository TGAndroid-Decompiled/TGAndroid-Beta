package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ajc extends an9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final fjc e;

    public ajc(fjc fjcVar) {
        this.e = fjcVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        bn9 bn9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = bn9Var.canScrollVertically(-1);
        h18.a(new c82(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            bn9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.co9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ajc.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ejc ejcVar = new ejc(this.e, viewGroup.getContext());
        ejcVar.setLayoutParams(new on9(-1, -2));
        return new co9(ejcVar);
    }
}
