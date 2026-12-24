package defpackage;

import android.content.Context;
public final class nce extends t43 {
    public final eo7 b;

    public nce(eo7 eo7Var) {
        super((byte) 4);
        this.b = eo7Var;
    }

    @Override
    public final Object a(Object obj) {
        tud w41Var;
        it5 it5Var = (it5) obj;
        Context b = this.b.b();
        p65.b.getClass();
        if (i75.a(b) >= 204700000) {
            w41Var = new o2d(b, it5Var);
        } else {
            w41Var = new w41(b, it5Var);
        }
        return new mve(it5Var, w41Var, nof.c());
    }
}
