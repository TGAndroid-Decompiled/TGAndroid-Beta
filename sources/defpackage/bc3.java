package defpackage;

import android.view.View;
public final class bc3 implements ac6, cc9, xb9 {
    public final byte a;
    public final Object b;

    public bc3(ck ckVar, int i, il8 il8Var, il8 il8Var2) {
        this.b = ckVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        r99 r99Var;
        s99 s99Var = (s99) this.b;
        if (this.a == 5 || (r99Var = s99Var.h0) == null || !(view instanceof q99)) {
            return false;
        }
        r99Var.k(s99Var, ((q99) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        dkVar.getClass();
        dkVar.y((ck) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((oua) this.b).a.H1(this.a);
    }

    public bc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
