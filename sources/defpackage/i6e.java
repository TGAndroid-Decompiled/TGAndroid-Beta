package defpackage;

import android.content.Context;
public final class i6e extends b43 {
    public final al7 b;

    public i6e(al7 al7Var) {
        super((byte) 4);
        this.b = al7Var;
    }

    @Override
    public final Object a(Object obj) {
        ood p41Var;
        nq5 nq5Var = (nq5) obj;
        Context b = this.b.b();
        c45.b.getClass();
        if (v45.a(b) >= 204700000) {
            p41Var = new jwc(b, nq5Var);
        } else {
            p41Var = new p41(b, nq5Var);
        }
        return new gpe(nq5Var, p41Var, iif.c());
    }
}
