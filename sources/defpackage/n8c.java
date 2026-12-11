package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class n8c extends xe9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final s8c e;

    public n8c(s8c s8cVar) {
        this.e = s8cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        ye9 ye9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = ye9Var.canScrollVertically(-1);
        m58.a(new a72(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            ye9Var.z0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.zf9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8c.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        r8c r8cVar = new r8c(this.e, viewGroup.getContext());
        r8cVar.setLayoutParams(new lf9(-1, -2));
        return new zf9(r8cVar);
    }
}
