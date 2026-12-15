package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class rac extends fg9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final wac e;

    public rac(wac wacVar) {
        this.e = wacVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        gg9 gg9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = gg9Var.canScrollVertically(-1);
        t68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            gg9Var.A0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.hh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rac.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        vac vacVar = new vac(this.e, viewGroup.getContext());
        vacVar.setLayoutParams(new tg9(-1, -2));
        return new hh9(vacVar);
    }
}
