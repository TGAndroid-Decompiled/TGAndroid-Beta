package defpackage;

import android.content.Context;
public final class bme extends f73 {
    public final fu7 b;

    public bme(fu7 fu7Var) {
        super((byte) 4);
        this.b = fu7Var;
    }

    @Override
    public final Object a(Object obj) {
        g4e q61Var;
        zy5 zy5Var = (zy5) obj;
        Context b = this.b.b();
        dc5.b.getClass();
        if (xc5.a(b) >= 204700000) {
            q61Var = new ccd(b, zy5Var);
        } else {
            q61Var = new q61(b, zy5Var);
        }
        return new y4f(zy5Var, q61Var, zxf.c());
    }
}
