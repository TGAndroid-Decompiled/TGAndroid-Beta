package defpackage;

import android.view.View;
public final class cf3 implements bl6, eo9, zn9 {
    public final byte a;
    public final Object b;

    public cf3(nl nlVar, int i, yw8 yw8Var, yw8 yw8Var2) {
        this.b = nlVar;
        this.a = i;
    }

    @Override
    public final boolean e(int i, View view) {
        ul9 ul9Var;
        vl9 vl9Var = (vl9) this.b;
        if (this.a == 5 || (ul9Var = vl9Var.k0) == null || !(view instanceof tl9)) {
            return false;
        }
        ul9Var.o(vl9Var, ((tl9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        olVar.getClass();
        olVar.v((nl) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((z7b) this.b).a.J1(this.a);
    }

    public cf3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
