package defpackage;

import android.view.View;
public final class ka3 implements e96, b99 {
    public final byte a;
    public final Object b;

    public ka3(tj tjVar, int i, ei8 ei8Var, ei8 ei8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override
    public final boolean e(int i, View view) {
        p69 p69Var;
        q69 q69Var = (q69) this.b;
        if (this.a == 5 || (p69Var = q69Var.h0) == null || !(view instanceof o69)) {
            return false;
        }
        p69Var.a(q69Var, ((o69) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y((tj) this.b, this.a);
    }

    public ka3(q69 q69Var, int i) {
        this.b = q69Var;
        this.a = i;
    }
}
