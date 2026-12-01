package defpackage;

import android.view.View;
public final class hb3 implements fb6, jb9 {
    public final byte a;
    public final Object b;

    public hb3(tj tjVar, int i, qk8 qk8Var, qk8 qk8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        x89 x89Var;
        y89 y89Var = (y89) this.b;
        if (this.a == 5 || (x89Var = y89Var.h0) == null || !(view instanceof w89)) {
            return false;
        }
        x89Var.j(y89Var, ((w89) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y((tj) this.b, this.a);
    }

    public hb3(y89 y89Var, int i) {
        this.b = y89Var;
        this.a = i;
    }
}
