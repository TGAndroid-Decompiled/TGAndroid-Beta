package defpackage;

import android.content.Context;
public final class r8e extends x43 {
    public final wm7 b;

    public r8e(wm7 wm7Var) {
        super((byte) 4);
        this.b = wm7Var;
    }

    @Override
    public final Object a(Object obj) {
        xqd z41Var;
        ss5 ss5Var = (ss5) obj;
        Context b = this.b.b();
        c65.b.getClass();
        if (v65.a(b) >= 204700000) {
            z41Var = new uyc(b, ss5Var);
        } else {
            z41Var = new z41(b, ss5Var);
        }
        return new qre(ss5Var, z41Var, rkf.c());
    }
}
