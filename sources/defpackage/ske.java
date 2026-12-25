package defpackage;

import android.content.Context;
public final class ske extends d73 {
    public final rt7 b;

    public ske(rt7 rt7Var) {
        super((byte) 4);
        this.b = rt7Var;
    }

    @Override
    public final Object a(Object obj) {
        x2e o61Var;
        vy5 vy5Var = (vy5) obj;
        Context b = this.b.b();
        ac5.b.getClass();
        if (uc5.a(b) >= 204700000) {
            o61Var = new sad(b, vy5Var);
        } else {
            o61Var = new o61(b, vy5Var);
        }
        return new p3f(vy5Var, o61Var, qwf.g());
    }
}
