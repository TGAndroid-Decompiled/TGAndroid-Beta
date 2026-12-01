package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class l5c extends sb9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final q5c e;

    public l5c(q5c q5cVar) {
        this.e = q5cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        tb9 tb9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = tb9Var.canScrollVertically(-1);
        k28.a(new h62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            tb9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.yc9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l5c.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        p5c p5cVar = new p5c(this.e, viewGroup.getContext());
        p5cVar.setLayoutParams(new kc9(-1, -2));
        return new yc9(p5cVar);
    }
}
