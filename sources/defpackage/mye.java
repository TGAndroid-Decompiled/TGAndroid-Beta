package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class mye extends bh9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final rye e;

    public mye(rye ryeVar) {
        this.e = ryeVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ch9 ch9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ch9Var.canScrollVertically(-1);
        p88.a(new t62(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            ch9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.ci9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mye.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        qye qyeVar = new qye(this.e, viewGroup.getContext());
        qyeVar.setLayoutParams(new oh9(-1, -2));
        return new ci9(qyeVar);
    }
}
