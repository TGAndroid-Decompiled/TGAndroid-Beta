package defpackage;

import android.view.View;
public final class na3 implements ha6, ha9 {
    public final byte a;
    public final Object b;

    public na3(uj ujVar, int i, mj8 mj8Var, mj8 mj8Var2) {
        this.b = ujVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        v79 v79Var;
        w79 w79Var = (w79) this.b;
        if (this.a == 5 || (v79Var = w79Var.h0) == null || !(view instanceof u79)) {
            return false;
        }
        v79Var.a(w79Var, ((u79) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        vj vjVar = (vj) obj;
        vjVar.getClass();
        vjVar.y((uj) this.b, this.a);
    }

    public na3(w79 w79Var, int i) {
        this.b = w79Var;
        this.a = i;
    }
}
