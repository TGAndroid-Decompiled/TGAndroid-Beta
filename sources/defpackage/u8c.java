package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class u8c extends gf9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final z8c e;

    public u8c(z8c z8cVar) {
        this.e = z8cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        hf9 hf9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = hf9Var.canScrollVertically(-1);
        x58.a(new d72(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            hf9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.ig9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8c.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        y8c y8cVar = new y8c(this.e, viewGroup.getContext());
        y8cVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(y8cVar);
    }
}
