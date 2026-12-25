package defpackage;

import android.view.View;
public final class if3 implements fl6, kn9, fn9 {
    public final byte a;
    public final Object b;

    public if3(pl plVar, int i, dw8 dw8Var, dw8 dw8Var2) {
        this.b = plVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        al9 al9Var;
        bl9 bl9Var = (bl9) this.b;
        if (this.a == 5 || (al9Var = bl9Var.k0) == null || !(view instanceof zk9)) {
            return false;
        }
        al9Var.y(bl9Var, ((zk9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        qlVar.getClass();
        qlVar.v((pl) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((h7b) this.b).a.J1(this.a);
    }

    public if3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
