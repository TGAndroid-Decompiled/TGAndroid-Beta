package defpackage;

import android.content.Context;
public final class d9e extends x43 {
    public final an7 b;

    public d9e(an7 an7Var) {
        super((byte) 4);
        this.b = an7Var;
    }

    @Override
    public final Object a(Object obj) {
        jrd z41Var;
        vs5 vs5Var = (vs5) obj;
        Context b = this.b.b();
        f65.b.getClass();
        if (y65.a(b) >= 204700000) {
            z41Var = new fzc(b, vs5Var);
        } else {
            z41Var = new z41(b, vs5Var);
        }
        return new cse(vs5Var, z41Var, dlf.c());
    }
}
