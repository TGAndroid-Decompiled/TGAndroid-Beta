package defpackage;

import android.content.Context;
public final class s3e extends i33 {
    public final vj7 b;

    public s3e(vj7 vj7Var) {
        super((byte) 4);
        this.b = vj7Var;
    }

    @Override
    public final Object a(Object obj) {
        yld c41Var;
        lp5 lp5Var = (lp5) obj;
        Context b = this.b.b();
        z25.b.getClass();
        if (s35.a(b) >= 204700000) {
            c41Var = new xtc(b, lp5Var);
        } else {
            c41Var = new c41(b, lp5Var);
        }
        return new sme(lp5Var, c41Var, tff.c());
    }
}
