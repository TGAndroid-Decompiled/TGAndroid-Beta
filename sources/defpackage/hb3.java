package defpackage;

import android.view.View;
public final class hb3 implements fb6, kb9 {
    public final byte a;
    public final Object b;

    public hb3(tj tjVar, int i, sk8 sk8Var, sk8 sk8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        z89 z89Var;
        a99 a99Var = (a99) this.b;
        if (this.a == 5 || (z89Var = a99Var.h0) == null || !(view instanceof y89)) {
            return false;
        }
        z89Var.j(a99Var, ((y89) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y((tj) this.b, this.a);
    }

    public hb3(a99 a99Var, int i) {
        this.b = a99Var;
        this.a = i;
    }
}
