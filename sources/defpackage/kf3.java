package defpackage;

import android.view.View;
public final class kf3 implements hl6, ko9, fo9 {
    public final byte a;
    public final Object b;

    public kf3(pl plVar, int i, dx8 dx8Var, dx8 dx8Var2) {
        this.b = plVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        am9 am9Var;
        bm9 bm9Var = (bm9) this.b;
        if (this.a == 5 || (am9Var = bm9Var.k0) == null || !(view instanceof zl9)) {
            return false;
        }
        am9Var.y(bm9Var, ((zl9) view).e, true, false);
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
        return ((g8b) this.b).a.I1(this.a);
    }

    public kf3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
