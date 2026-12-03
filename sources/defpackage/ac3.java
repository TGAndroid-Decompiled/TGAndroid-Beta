package defpackage;

import android.view.View;
public final class ac3 implements yb6, bc9 {
    public final byte a;
    public final Object b;

    public ac3(bk bkVar, int i, hl8 hl8Var, hl8 hl8Var2) {
        this.b = bkVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        p99 p99Var;
        q99 q99Var = (q99) this.b;
        if (this.a == 5 || (p99Var = q99Var.h0) == null || !(view instanceof o99)) {
            return false;
        }
        p99Var.k(q99Var, ((o99) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        ckVar.getClass();
        ckVar.y((bk) this.b, this.a);
    }

    public ac3(q99 q99Var, int i) {
        this.b = q99Var;
        this.a = i;
    }
}
