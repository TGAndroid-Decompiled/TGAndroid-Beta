package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class i4e extends no9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final n4e e;

    public i4e(n4e n4eVar) {
        this.e = n4eVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        oo9 oo9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = oo9Var.canScrollVertically(-1);
        re8.a(new s82(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            oo9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.pp9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4e.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        m4e m4eVar = new m4e(this.e, viewGroup.getContext());
        m4eVar.setLayoutParams(new bp9(-1, -2));
        return new pp9(m4eVar);
    }
}
