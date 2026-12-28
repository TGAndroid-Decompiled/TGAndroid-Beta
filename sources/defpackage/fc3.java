package defpackage;

import android.view.View;
public final class fc3 implements we6, af9, ve9 {
    public final byte a;
    public final Object b;

    public fc3(al alVar, int i, oo8 oo8Var, oo8 oo8Var2) {
        this.b = alVar;
        this.a = i;
    }

    @Override
    public final boolean f(int i, View view) {
        uc9 uc9Var;
        vc9 vc9Var = (vc9) this.b;
        if (this.a == 5 || (uc9Var = vc9Var.k0) == null || !(view instanceof tc9)) {
            return false;
        }
        uc9Var.B(vc9Var, ((tc9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        blVar.getClass();
        blVar.w((al) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((xwa) this.b).a.J1(this.a);
    }

    public fc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
