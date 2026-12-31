package defpackage;

import android.view.View;
public final class ra3 implements mb6, hb9, cb9 {
    public final byte a;
    public final Object b;

    public ra3(cl clVar, int i, ml8 ml8Var, ml8 ml8Var2) {
        this.b = clVar;
        this.a = i;
    }

    @Override
    public final boolean f(int i, View view) {
        b99 b99Var;
        c99 c99Var = (c99) this.b;
        if (this.a == 5 || (b99Var = c99Var.k0) == null || !(view instanceof a99)) {
            return false;
        }
        b99Var.o0(c99Var, ((a99) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        dlVar.getClass();
        dlVar.w((cl) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((asa) this.b).a.J1(this.a);
    }

    public ra3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
