package defpackage;

import android.content.Context;
public final class lje extends b63 {
    public final ts7 b;

    public lje(ts7 ts7Var) {
        super((byte) 4);
        this.b = ts7Var;
    }

    @Override
    public final Object a(Object obj) {
        s1e q51Var;
        sx5 sx5Var = (sx5) obj;
        Context b = this.b.b();
        va5.b.getClass();
        if (ob5.a(b) >= 204700000) {
            q51Var = new q9d(b, sx5Var);
        } else {
            q51Var = new q51(b, sx5Var);
        }
        return new k2f(sx5Var, q51Var, mvf.c());
    }
}
