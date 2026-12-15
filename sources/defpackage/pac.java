package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class pac extends dg9 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final uac e;

    public pac(uac uacVar) {
        this.e = uacVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        eg9 eg9Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = eg9Var.canScrollVertically(-1);
        r68.a(new z62(this, arrayList, (byte) 7), true).c(this);
        if (!canScrollVertically) {
            eg9Var.A0(0);
        }
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(defpackage.fh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pac.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        tac tacVar = new tac(this.e, viewGroup.getContext());
        tacVar.setLayoutParams(new rg9(-1, -2));
        return new fh9(tacVar);
    }
}
