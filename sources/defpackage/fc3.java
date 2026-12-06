package defpackage;

import android.view.View;
public final class fc3 implements pc6, sd9, nd9 {
    public final byte a;
    public final Object b;

    public fc3(ik ikVar, int i, wm8 wm8Var, wm8 wm8Var2) {
        this.b = ikVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        hb9 hb9Var;
        ib9 ib9Var = (ib9) this.b;
        if (this.a == 5 || (hb9Var = ib9Var.h0) == null || !(view instanceof gb9)) {
            return false;
        }
        hb9Var.p(ib9Var, ((gb9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        jkVar.getClass();
        jkVar.y((ik) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((jwa) this.b).a.H1(this.a);
    }

    public fc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
