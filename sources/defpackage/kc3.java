package defpackage;

import android.view.View;
public final class kc3 implements ud6, xe9, se9 {
    public final byte a;
    public final Object b;

    public kc3(ok okVar, int i, do8 do8Var, do8 do8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        mc9 mc9Var;
        nc9 nc9Var = (nc9) this.b;
        if (this.a == 5 || (mc9Var = nc9Var.h0) == null || !(view instanceof lc9)) {
            return false;
        }
        mc9Var.m(nc9Var, ((lc9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y((ok) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((fxa) this.b).a.H1(this.a);
    }

    public kc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
