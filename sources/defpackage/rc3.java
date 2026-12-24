package defpackage;

import android.view.View;
public final class rc3 implements gf6, rh9, mh9 {
    public final byte a;
    public final Object b;

    public rc3(ok okVar, int i, pq8 pq8Var, pq8 pq8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean e(int i, View view) {
        gf9 gf9Var;
        hf9 hf9Var = (hf9) this.b;
        if (this.a == 5 || (gf9Var = hf9Var.h0) == null || !(view instanceof ff9)) {
            return false;
        }
        gf9Var.b(hf9Var, ((ff9) view).e, true, false);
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
        return ((m0b) this.b).a.I1(this.a);
    }

    public rc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
