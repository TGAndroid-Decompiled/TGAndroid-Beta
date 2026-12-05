package defpackage;

import android.view.View;
public final class ac3 implements kc6, jd9, ed9 {
    public final byte a;
    public final Object b;

    public ac3(ck ckVar, int i, pm8 pm8Var, pm8 pm8Var2) {
        this.b = ckVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        ya9 ya9Var;
        za9 za9Var = (za9) this.b;
        if (this.a == 5 || (ya9Var = za9Var.h0) == null || !(view instanceof xa9)) {
            return false;
        }
        ya9Var.j(za9Var, ((xa9) view).e, true, false);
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
        return ((bwa) this.b).a.G1(this.a);
    }

    public ac3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
