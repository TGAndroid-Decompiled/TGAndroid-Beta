package defpackage;

import android.view.View;
public final class qt implements rcb {
    public final View a;
    public final rrc b;
    public final st c;

    public qt(st stVar, View view, rrc rrcVar) {
        this.c = stVar;
        this.a = view;
        this.b = rrcVar;
    }

    @Override
    public final void a() {
        l49 l49Var = ((pt) this.a).f;
        if (l49Var != null) {
            l49Var.a(true, true);
        }
        xo6 xo6Var = this.c.a;
        rrc rrcVar = this.b;
        xo6Var.k(rrcVar.set.id, rrcVar);
    }
}
