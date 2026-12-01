package defpackage;

import android.view.View;
public final class hb3 implements fb6, gb9 {
    public final byte a;
    public final Object b;

    public hb3(tj tjVar, int i, ok8 ok8Var, ok8 ok8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        v89 v89Var;
        w89 w89Var = (w89) this.b;
        if (this.a == 5 || (v89Var = w89Var.h0) == null || !(view instanceof u89)) {
            return false;
        }
        v89Var.j(w89Var, ((u89) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y((tj) this.b, this.a);
    }

    public hb3(w89 w89Var, int i) {
        this.b = w89Var;
        this.a = i;
    }
}
