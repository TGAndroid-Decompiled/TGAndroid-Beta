package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class gac extends zf9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final lac e;

    public gac(lac lacVar) {
        this.e = lacVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ag9 ag9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ag9Var.canScrollVertically(-1);
        n68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            ag9Var.A0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.bh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gac.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        kac kacVar = new kac(this.e, viewGroup.getContext());
        kacVar.setLayoutParams(new ng9(-1, -2));
        return new bh9(kacVar);
    }
}
