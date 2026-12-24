package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class elc extends to9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final jlc e;

    public elc(jlc jlcVar) {
        this.e = jlcVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        uo9 uo9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = uo9Var.canScrollVertically(-1);
        v28.a(new z82(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            uo9Var.B0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.vp9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.elc.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ilc ilcVar = new ilc(this.e, viewGroup.getContext());
        ilcVar.setLayoutParams(new hp9(-1, -2));
        return new vp9(ilcVar);
    }
}
