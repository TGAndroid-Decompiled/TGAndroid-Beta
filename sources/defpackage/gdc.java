package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class gdc extends ai9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final ldc e;

    public gdc(ldc ldcVar) {
        this.e = ldcVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        bi9 bi9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = bi9Var.canScrollVertically(-1);
        kw7.a(new u62(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            bi9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.cj9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gdc.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        kdc kdcVar = new kdc(this.e, viewGroup.getContext());
        kdcVar.setLayoutParams(new oi9(-1, -2));
        return new cj9(kdcVar);
    }
}
