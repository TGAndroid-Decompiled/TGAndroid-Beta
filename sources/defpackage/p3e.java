package defpackage;

import android.content.Context;
public final class p3e extends i33 {
    public final uj7 b;

    public p3e(uj7 uj7Var) {
        super((byte) 4);
        this.b = uj7Var;
    }

    @Override
    public final Object a(Object obj) {
        vld c41Var;
        kp5 kp5Var = (kp5) obj;
        Context b = this.b.b();
        y25.b.getClass();
        if (r35.a(b) >= 204700000) {
            c41Var = new utc(b, kp5Var);
        } else {
            c41Var = new c41(b, kp5Var);
        }
        return new pme(kp5Var, c41Var, qff.c());
    }
}
