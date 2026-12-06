package defpackage;

import android.content.Context;
public final class n6e extends g43 {
    public final gl7 b;

    public n6e(gl7 gl7Var) {
        super((byte) 4);
        this.b = gl7Var;
    }

    @Override
    public final Object a(Object obj) {
        tod u41Var;
        uq5 uq5Var = (uq5) obj;
        Context b = this.b.b();
        i45.b.getClass();
        if (b55.a(b) >= 204700000) {
            u41Var = new qwc(b, uq5Var);
        } else {
            u41Var = new u41(b, uq5Var);
        }
        return new mpe(uq5Var, u41Var, oif.c());
    }
}
