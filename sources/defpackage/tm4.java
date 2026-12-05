package defpackage;

import java.io.Serializable;
public final class tm4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(y16 y16Var, boolean z) {
        xc5 xc5Var = (xc5) this.d;
        if (((y16) this.c) != y16Var) {
            pl.r(xc5Var);
            this.c = y16Var;
            if (z) {
                ((pw9) this.b).a(y16Var);
            }
            if (y16Var == y16.b || y16Var == y16.c) {
                pl.f3(xc5Var, this.a);
            }
        }
    }
}
