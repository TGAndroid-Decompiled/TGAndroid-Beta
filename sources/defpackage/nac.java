package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class nac extends cg9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final sac e;

    public nac(sac sacVar) {
        this.e = sacVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        dg9 dg9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = dg9Var.canScrollVertically(-1);
        q68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            dg9Var.A0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.eh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nac.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        rac racVar = new rac(this.e, viewGroup.getContext());
        racVar.setLayoutParams(new qg9(-1, -2));
        return new eh9(racVar);
    }
}
