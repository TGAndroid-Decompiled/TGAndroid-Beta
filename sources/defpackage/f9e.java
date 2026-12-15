package defpackage;

import android.content.Context;
public final class f9e extends x43 {
    public final cn7 b;

    public f9e(cn7 cn7Var) {
        super((byte) 4);
        this.b = cn7Var;
    }

    @Override
    public final Object a(Object obj) {
        lrd z41Var;
        xs5 xs5Var = (xs5) obj;
        Context b = this.b.b();
        h65.b.getClass();
        if (a75.a(b) >= 204700000) {
            z41Var = new hzc(b, xs5Var);
        } else {
            z41Var = new z41(b, xs5Var);
        }
        return new ese(xs5Var, z41Var, flf.c());
    }
}
