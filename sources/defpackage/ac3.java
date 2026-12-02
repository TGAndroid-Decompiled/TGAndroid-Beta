package defpackage;

import android.view.View;
public final class ac3 implements zb6, cc9 {
    public final byte a;
    public final Object b;

    public ac3(bk bkVar, int i, il8 il8Var, il8 il8Var2) {
        this.b = bkVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        q99 q99Var;
        r99 r99Var = (r99) this.b;
        if (this.a == 5 || (q99Var = r99Var.h0) == null || !(view instanceof p99)) {
            return false;
        }
        q99Var.k(r99Var, ((p99) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        ckVar.getClass();
        ckVar.y((bk) this.b, this.a);
    }

    public ac3(r99 r99Var, int i) {
        this.b = r99Var;
        this.a = i;
    }
}
