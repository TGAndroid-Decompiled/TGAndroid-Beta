package defpackage;

import java.io.Serializable;
public final class gd3 extends q13 {
    public Object a;
    public Object b;
    public Serializable c;
    public zp9 d;
    public boolean e;
    public int f;
    public Object h;
    public final ld3 n;
    public int r;

    public gd3(ld3 ld3Var, q13 q13Var) {
        super(q13Var);
        this.n = ld3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= Integer.MIN_VALUE;
        return this.n.h(false, this);
    }
}
