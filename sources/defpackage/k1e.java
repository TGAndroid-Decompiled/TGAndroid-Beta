package defpackage;

import android.content.Context;
public final class k1e extends k33 {
    public final ni7 b;

    public k1e(ni7 ni7Var) {
        super((byte) 4);
        this.b = ni7Var;
    }

    @Override
    public final Object a(Object obj) {
        pjd q41Var;
        fo5 fo5Var = (fo5) obj;
        Context b = this.b.b();
        b25.b.getClass();
        if (u25.a(b) >= 204700000) {
            q41Var = new urc(b, fo5Var);
        } else {
            q41Var = new q41(b, fo5Var);
        }
        return new kke(fo5Var, q41Var, ldf.c());
    }
}
