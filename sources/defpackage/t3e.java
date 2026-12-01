package defpackage;

import android.content.Context;
public final class t3e extends i33 {
    public final vj7 b;

    public t3e(vj7 vj7Var) {
        super((byte) 4);
        this.b = vj7Var;
    }

    @Override
    public final Object a(Object obj) {
        zld c41Var;
        kp5 kp5Var = (kp5) obj;
        Context b = this.b.b();
        y25.b.getClass();
        if (r35.a(b) >= 204700000) {
            c41Var = new ztc(b, kp5Var);
        } else {
            c41Var = new c41(b, kp5Var);
        }
        return new tme(kp5Var, c41Var, uff.c());
    }
}
