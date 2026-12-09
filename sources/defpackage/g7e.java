package defpackage;

import android.content.Context;
public final class g7e extends m43 {
    public final mm7 b;

    public g7e(mm7 mm7Var) {
        super((byte) 4);
        this.b = mm7Var;
    }

    @Override
    public final Object a(Object obj) {
        mpd z41Var;
        yr5 yr5Var = (yr5) obj;
        Context b = this.b.b();
        m55.b.getClass();
        if (f65.a(b) >= 204700000) {
            z41Var = new kxc(b, yr5Var);
        } else {
            z41Var = new z41(b, yr5Var);
        }
        return new fqe(yr5Var, z41Var, hjf.c());
    }
}
